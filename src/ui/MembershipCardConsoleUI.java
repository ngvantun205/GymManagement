package ui;

import service.IMembershipCardService;

import java.time.LocalDate;

public class MembershipCardConsoleUI {
    private final IMembershipCardService membershipCardService;
    public MembershipCardConsoleUI(IMembershipCardService membershipCardService){
        this.membershipCardService = membershipCardService;
    }
    public void startMembershipCardMenu() {
        boolean running = true;
        while (running) {
            printMembershipCardMenu();
            int choice = ReadRequiredInput.readIntInput();
            switch (choice) {
                case 1:
                    handleCreateMembershipCard();
                    break;
                case 2:
                    handleListMembershipCard();
                    break;
                case 3:
                    handleListActiveMembershipCard();
                case 4:
                    handleDeleteMembershipCard();
                    break;
                case 5:
                    handleCheckoutMembershipCard();
                    break;
                case 6:
                    handleUpdateMembershipCard();
                    break;
                case 7:

                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose again.");
            }
        }
    }
    public void printMembershipCardMenu(){
        System.out.println("1. Create membership card");
        System.out.println("2. List membership card");
        System.out.println("3. List active membership card");
        System.out.println("4. Delete membership card");
        System.out.println("5. Checkout membership card");
        System.out.println("6. Update membership card");
        System.out.println("7. Activate or Deactivate membership card");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }



    private void handleCreateMembershipCard(){
        String memberId = ReadRequiredInput.readRequiredString("Member ID");
        String gymPackageId = ReadRequiredInput.readRequiredString("Gym Package ID");
        LocalDate startDate = ReadRequiredInput.readDate("start date: ");
        LocalDate endDate = ReadRequiredInput.readDate("end date: ");
        try{
            membershipCardService.createMembershipCard(memberId, gymPackageId, startDate, endDate);
            System.out.println("Create membership card successfully!");
        } catch (Exception e){
            System.out.println("Create membership card fail with error " + e.toString());
        }
    }
    private void handleListMembershipCard(){
        System.out.println("===== LIST MEMBERSHIP CARD =====");
        var membershipCards = membershipCardService.readAllMembershipCard();
        for(var card : membershipCards){
            System.out.println("ID: " + card.getId() + "; MemberID: " + card.getMemberId() + "; Gym Package ID: " + card.getPackageId() + "; Start Date: " + card.getStartDate() + "; End Date: " + card.getEndDate() + "; Status: " + card.getStatus());
        }
    }
    private void handleListActiveMembershipCard(){
        System.out.println("===== LIST ACTIVE MEMBERSHIP CARD =====");
        var membershipCards = membershipCardService.readActiveMembershipCard();
        for(var card : membershipCards){
            System.out.println("ID: " + card.getId() + "; MemberID: " + card.getMemberId() + "; Gym Package ID: " + card.getPackageId() + "; Start Date: " + card.getStartDate() + "; End Date: " + card.getEndDate() + "; Status: " + card.getStatus());
        }
    }
    private void handleDeleteMembershipCard(){
        String id = ReadRequiredInput.readRequiredString("Membership Card ID to delete");
        try{
            membershipCardService.deleteMembershipCard(id);
            System.out.println("Delete membership card successfully!");
        } catch (Exception e){
            System.out.println("Delete membership card failed! ERROR: " + e.toString());
        }
    }
    private void handleCheckoutMembershipCard(){
        String id = ReadRequiredInput.readRequiredString("Membership Card ID");
        try{
            var card = membershipCardService.getMembershipCardById(id);
            System.out.println("ID: " + card.getId() + "; MemberID: " + card.getMemberId() + "; Gym Package ID: " + card.getPackageId() + "; Start Date: " + card.getStartDate() + "; End Date: " + card.getEndDate() + "; Status: " + card.getStatus());
        } catch (Exception e){
            System.err.println("ERROR: " + e.toString());
        }
    }
    private void handleUpdateMembershipCard(){
        String id = ReadRequiredInput.readRequiredString("Membership Card ID to update");
        String memberId = ReadRequiredInput.readRequiredString("Member ID");
        String gymPackageId = ReadRequiredInput.readRequiredString("Gym Package ID");
        LocalDate startDate = ReadRequiredInput.readDate("start date: ");
        LocalDate endDate = ReadRequiredInput.readDate("end date: ");
        boolean isActive = ReadRequiredInput.readBoolean("is active");
        try{
            membershipCardService.updateMembershipCard(id, memberId, gymPackageId, startDate, endDate, isActive);
            System.out.println("Update membership card successfully!");
        } catch (Exception e) {
            System.err.println("Update membership card failed! ERROR: " + e.toString());
        }
    }
    private void handleActivateOrDeactivateMembershipCard(){
        String id = ReadRequiredInput.readRequiredString("id");
        try {
            membershipCardService.activeOrDeactivateMembershipCard(id);
        } catch (Exception e){
            System.err.println("ERROR: " + e);
        }
    }

    public void seedMembershipCardsData() {
        try {
            membershipCardService.createMembershipCard("MEM001", "PKG001", LocalDate.now(), LocalDate.now().plusMonths(1));
            membershipCardService.createMembershipCard("MEM002", "PKG002", LocalDate.now(), LocalDate.now().plusMonths(3));
            membershipCardService.createMembershipCard("MEM003", "PKG003", LocalDate.now(), LocalDate.now().plusMonths(6));
            membershipCardService.createMembershipCard("MEM004", "PKG004", LocalDate.now(), LocalDate.now().plusMonths(12));
            membershipCardService.createMembershipCard("MEM005", "PKG005", LocalDate.now(), LocalDate.now().plusMonths(1));
            membershipCardService.createMembershipCard("MEM006", "PKG006", LocalDate.now(), LocalDate.now().plusMonths(3));
            membershipCardService.createMembershipCard("MEM007", "PKG007", LocalDate.now(), LocalDate.now().plusMonths(6));
            membershipCardService.createMembershipCard("MEM008", "PKG008", LocalDate.now(), LocalDate.now().plusMonths(12));
            membershipCardService.createMembershipCard("MEM009", "PKG009", LocalDate.now(), LocalDate.now().plusMonths(1));
            membershipCardService.createMembershipCard("MEM010", "PKG010", LocalDate.now(), LocalDate.now().plusMonths(3));
            membershipCardService.createMembershipCard("MEM011", "PKG011", LocalDate.now(), LocalDate.now().plusMonths(6));
            membershipCardService.createMembershipCard("MEM012", "PKG012", LocalDate.now(), LocalDate.now().plusMonths(12));
            membershipCardService.createMembershipCard("MEM013", "PKG013", LocalDate.now(), LocalDate.now().plusMonths(1));
            membershipCardService.createMembershipCard("MEM014", "PKG014", LocalDate.now(), LocalDate.now().plusMonths(3));
            membershipCardService.createMembershipCard("MEM015", "PKG015", LocalDate.now(), LocalDate.now().plusMonths(6));
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

}
