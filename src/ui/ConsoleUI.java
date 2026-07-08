package ui;

import model.GymPackage;
import model.MembershipCard;
import service.IGymPackageService;
import service.IMembershipCardService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ConsoleUI {
    private final Scanner scanner;
    private final GymPackageConsoleUI gymPackageConsoleUI;
    private final MembershipCardConsoleUI membershipCardConsoleUI;
    private final MemberConsoleUI memberConsoleUI;

    public ConsoleUI(GymPackageConsoleUI gymPackageConsoleUI, MembershipCardConsoleUI membershipCardConsoleUI, MemberConsoleUI memberConsoleUI){
        this.gymPackageConsoleUI = gymPackageConsoleUI;
        this.membershipCardConsoleUI = membershipCardConsoleUI;
        this.memberConsoleUI = memberConsoleUI;
        scanner = new Scanner(System.in);
    }

    public void start(){

        /*gymPackageConsoleUI.seedGymPackageData();
        membershipCardConsoleUI.seedMembershipCardsData();
        memberConsoleUI.seedMemberData();*/

        boolean running = true;
        while(running) {
            System.out.println("\n===== GYM MANAGEMENT SYSTEM =====");
            printMainMenu();
            int choice = ReadRequiredInput.readIntInput();
            switch (choice) {
                case 1:
                    gymPackageConsoleUI.startGymPackageMenu();
                    break;
                case 2:
                    membershipCardConsoleUI.startMembershipCardMenu();
                    break;
                case 3:
                    memberConsoleUI.startMemberMenu();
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
}
