package ui;

import model.GymPackage;
import model.MembershipCard;
import service.IGymPackageService;
import service.IMembershipCardService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ConsoleUI {
    private final IGymPackageService gymPackageService;
    private final IMembershipCardService membershipCardService;
    private final Scanner scanner;
    public ConsoleUI(IGymPackageService gymPackageService, IMembershipCardService membershipCardService){
        this.gymPackageService = gymPackageService;
        this.membershipCardService = membershipCardService;
        scanner = new Scanner(System.in);
    }
    public void start(){
        seedGymPackageData();
        seedMembershipCardsData();
        boolean running = true;
        while(running) {
            System.out.println("\n===== GYM MANAGEMENT SYSTEM =====");
            printMainMenu();
            int choice = readIntInput();
            switch (choice) {
                case 1:
                    startGymPackageMenu();
                    break;
                case 2:
                    startMembershipCardMenu();
                    break;
                case 3:
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please choose again!");
                    break;
            }
        }
    }
    private void printMainMenu(){
        System.out.println("1. Manage gym package");
        System.out.println("2. Manage membership card");
        System.out.println("3. Manage member: ");
        System.out.print("Choose: ");
    }
    public void startGymPackageMenu() {
        boolean running = true;
        while (running) {
            printGymPackageMenu();
            int choice = readIntInput();
            switch (choice) {
                case 1:
                    handleCreateGymPackage();
                    break;
                case 2:
                    handleListGymPackage();
                    break;
                case 3:
                    handleDeleteGymPackage();
                    break;
                case 4:
                    handleCheckoutGymPackage();
                    break;
                case 5:
                    handleUpdateGymPackage();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose again.");
            }
        }
    }
    public void printGymPackageMenu(){
        System.out.println("1. Create gym package");
        System.out.println("2. List gym package");
        System.out.println("3. Delete gym package");
        System.out.println("4. Checkout gym package");
        System.out.println("5. Update gym package");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }

    public void startMembershipCardMenu() {
        boolean running = true;
        while (running) {
            printMembershipCardMenu();
            int choice = readIntInput();
            switch (choice) {
                case 1:
                    handleCreateMembershipCard();
                    break;
                case 2:
                    handleListMembershipCard();
                    break;
                case 3:
                    handleDeleteMembershipCard();
                    break;
                case 4:
                    handleCheckoutMembershipCard();
                    break;
                case 5:
                    handleUpdateMembershipCard();
                    break;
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
        System.out.println("3. Delete membership card");
        System.out.println("4. Checkout membership card");
        System.out.println("5. Update membership card");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }

    private void handleCreateGymPackage(){
        String name = readRequiredString("Gym Package name");
        int durationMonths = readNonNegativeInt("duration months");
        double price = readNonNegativeDouble("price");
        try {
            gymPackageService.createGymPackage(name, durationMonths, price);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    private void handleListGymPackage(){
        System.out.println("LIST OF GYM PACKAGE");
        var gymPackages = gymPackageService.readAllGymPackage();
        for(GymPackage gymPackage : gymPackages){
            System.out.println("ID: " + gymPackage.getId() + "; Name: " + gymPackage.getName() + "; Duration Months: " + gymPackage.getDurationMonths() + "; Price: " + gymPackage.getPrice() + "; ");
        }
    }
    private void handleDeleteGymPackage(){
        String id = readRequiredString("Gym Package ID to delete: ");
        try {
            gymPackageService.deleteGymPackage(id);
        } catch (Exception e){
            System.out.println("ERROR: " + e.toString());
        }
    }
    private void handleCheckoutGymPackage(){
        String id = readRequiredString("Gym Package ID: ");
        try{
            gymPackageService.getGymPackageById(id);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.toString());
        }
    }
    private void handleUpdateGymPackage(){
        String id = readRequiredString("Gym Package ID to update: ");
        try{
            String name = readRequiredString("Gym Package name: ");
            int durationMonths = readNonNegativeInt("duration months");
            double price = readNonNegativeDouble("price");
            gymPackageService.updateGymPackage(id, new GymPackage(name, durationMonths, price));
        } catch (Exception e){
            System.out.println("ERROR: " + e.toString());
        }
    }

    private void handleCreateMembershipCard(){
        String memberId = readRequiredString("Member ID");
        String gymPackageId = readRequiredString("Gym Package ID");
        LocalDate startDate = readDate("start date: ");
        LocalDate endDate = readDate("end date: ");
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
    private void handleDeleteMembershipCard(){
        String id = readRequiredString("Membership Card ID to delete");
        try{
            membershipCardService.deleteMembershipCard(id);
            System.out.println("Delete membership card successfully!");
        } catch (Exception e){
            System.out.println("Delete membership card failed! ERROR: " + e.toString());
        }
    }
    private void handleCheckoutMembershipCard(){
        String id = readRequiredString("Membership Card ID");
        try{
            var card = membershipCardService.getMembershipCardById(id);
            System.out.println("ID: " + card.getId() + "; MemberID: " + card.getMemberId() + "; Gym Package ID: " + card.getPackageId() + "; Start Date: " + card.getStartDate() + "; End Date: " + card.getEndDate() + "; Status: " + card.getStatus());
        } catch (Exception e){
            System.out.println("ERROR: " + e.toString());
        }
    }
    private void handleUpdateMembershipCard(){
        String id = readRequiredString("Membership Card ID to update");
        String memberId = readRequiredString("Member ID");
        String gymPackageId = readRequiredString("Gym Package ID");
        LocalDate startDate = readDate("start date: ");
        LocalDate endDate = readDate("end date: ");
        try{
            membershipCardService.updateMembershipCard(id, new MembershipCard(memberId, gymPackageId, startDate, endDate));
            System.out.println("Update membership card successfully!");
        } catch (Exception e) {
            System.out.println("Update membership card failed! ERROR: " + e.toString());
        }
    }

    private int readIntInput() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException ex) {
            return -1;
        }
    }
    private String readRequiredString(String prompt){
        while(true){
            System.out.println("Enter " + prompt + ": ");
            String response = scanner.nextLine().trim();
            if(!response.isEmpty()){
                return response;
            }
            System.out.println("Value is required. Please try again.");
        }
    }
    private int readNonNegativeInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(raw);
                if (value < 0) {
                    System.out.println("Value must be >= 0.");
                    continue;
                }
                return value;
            } catch (NumberFormatException ex) {
                System.out.println("Invalid integer. Please try again.");
            }
        }
    }

    private double readNonNegativeDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(raw);
                if (value < 0) {
                    System.out.println("Value must be >= 0.");
                    continue;
                }
                return value;
            } catch (NumberFormatException ex) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    private LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try {
                return LocalDate.parse(raw);
            } catch (DateTimeParseException ex) {
                System.out.println("Invalid date format. Use yyyy-MM-dd.");
            }
        }
    }
    private void seedGymPackageData() {
        try {
            gymPackageService.createGymPackage("1 Tháng Cơ Bản", 1, 300000);
            gymPackageService.createGymPackage("1 Tháng Nâng Cao", 1, 450000);
            gymPackageService.createGymPackage("1 Tháng VIP", 1, 700000);

            gymPackageService.createGymPackage("3 Tháng Cơ Bản", 3, 850000);
            gymPackageService.createGymPackage("3 Tháng Nâng Cao", 3, 1200000);
            gymPackageService.createGymPackage("3 Tháng VIP", 3, 1800000);

            gymPackageService.createGymPackage("6 Tháng Cơ Bản", 6, 1600000);
            gymPackageService.createGymPackage("6 Tháng Nâng Cao", 6, 2200000);
            gymPackageService.createGymPackage("6 Tháng VIP", 6, 3300000);

            gymPackageService.createGymPackage("12 Tháng Cơ Bản", 12, 3000000);
            gymPackageService.createGymPackage("12 Tháng Nâng Cao", 12, 4200000);
            gymPackageService.createGymPackage("12 Tháng VIP", 12, 6000000);

            gymPackageService.createGymPackage("Sinh Viên 3 Tháng", 3, 700000);
            gymPackageService.createGymPackage("Gia Đình 6 Tháng", 6, 5000000);
            gymPackageService.createGymPackage("Doanh Nghiệp 12 Tháng", 12, 10000000);

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
    private void seedMembershipCardsData() {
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
