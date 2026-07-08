package ui;

import model.Member;
import model.NormalMember;
import service.IMemberService;

import java.util.List;
import java.util.Scanner;

public class MemberConsoleUI {
    private final Scanner scanner;
    private final IMemberService memberService;
    public MemberConsoleUI( IMemberService memberService){
        this.memberService = memberService;
        scanner = new Scanner(System.in);
    }
    public void startMemberMenu() {
        boolean running = true;
        while (running) {
            printMemberMenu();
            int choice = ReadRequiredInput.readIntInput();
            switch (choice) {
                case 1:
                    handleCreateMember();
                    break;
                case 2:
                    handleListMember();
                    break;
                case 3:
                    handleDeleteMember();
                    break;
                case 4:
                    handleCheckoutMember();
                    break;
                case 5:
                    handleUpdateMember();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose again.");
            }
        }
    }
    public void printMemberMenu(){
        System.out.println("1. Create member");
        System.out.println("2. List members");
        System.out.println("3. Delete member");
        System.out.println("4. Checkout member");
        System.out.println("5. Update member");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }
    private void handleCreateMember(){
        System.out.println("Create Normal member(1) or VIP member(2)? ");
        int choice = ReadRequiredInput.readIntInput();
        String name = ReadRequiredInput.readRequiredString("name");
        String phone = ReadRequiredInput.readRequiredString("phone");
        String email = ReadRequiredInput.readRequiredString("email");
        switch (choice){
            case 1:
                try {
                    memberService.createMember(name, phone, email);
                } catch (Exception e){
                    System.out.printf("ERROR: " + e.toString());
                }
                break;
            case 2:
                double discountRate = ReadRequiredInput.readNonNegativeDouble("discount rate");
                try {
                    memberService.createMember(name, phone, email, discountRate);
                } catch (Exception e){
                    System.out.printf("ERROR: " + e.toString());
                }
        }
    }
    private void handleListMember(){
        List<Member> members = memberService.readAllMember();
        for(Member member : members){
            System.out.println("ID: " + member.getId() + "; Name: " + member.getName() + "; Phone number: " + member.getPhone() + "; Email: " + member.getEmail()+ "; Join Date: " + member.getJoinDate());
        }
    }
    private void handleCheckoutMember(){
        try{
            memberService.checkoutMember(ReadRequiredInput.readRequiredString("ID"));
        } catch (Exception e){
            System.out.printf("ERROR: " + e.toString());
        }
    }
    private void handleUpdateMember(){
        String id = ReadRequiredInput.readRequiredString("ID");
        String name = ReadRequiredInput.readRequiredString("name");
        String phone = ReadRequiredInput.readRequiredString("phone");
        String email = ReadRequiredInput.readRequiredString("email");
        try {
            var member = memberService.checkoutMember(id);
            if(member instanceof NormalMember normalMember) {
                memberService.createMember(name, phone, email);
            }
            else {
                double discountRate = ReadRequiredInput.readNonNegativeDouble("discount rate");
                memberService.createMember(name, phone, email, discountRate);
            }
        } catch (Exception e) {
            System.out.printf("ERROR: " + e.toString());
        }
    }
    private void handleDeleteMember(){
        String id = ReadRequiredInput.readRequiredString("ID");
        try {
            memberService.deleteMember(id);
        } catch (Exception e) {
            System.out.printf("ERROR: " + e.toString());
        }
    }

    public void seedMemberData() {
        try {
            // Member thường
            memberService.createMember("Nguyen Van Tuan", "0345678910", "vantuan2012@gmail.com");
            memberService.createMember("Tran Thi Lan", "0912345678", "lan.tran@gmail.com");
            memberService.createMember("Le Minh Anh", "0987654321", "minhanh@gmail.com");
            memberService.createMember("Pham Quoc Bao", "0901122334", "quocbao@gmail.com");
            memberService.createMember("Hoang Gia Huy", "0933445566", "giahuy@gmail.com");

            // Member VIP
            memberService.createMember("Nguyen Thi Hoa", "0977111222", "hoa.vip@gmail.com", 0.10);
            memberService.createMember("Do Van Nam", "0966333444", "nam.vip@gmail.com", 0.15);
            memberService.createMember("Bui Thanh Son", "0955222333", "son.vip@gmail.com", 0.20);
            memberService.createMember("Vo Minh Chau", "0944111222", "chau.vip@gmail.com", 0.05);
            memberService.createMember("Dang Quang Hieu", "0922555777", "hieu.vip@gmail.com", 0.25);

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

}
