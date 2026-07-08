package ui;

import model.GymPackage;
import service.IGymPackageService;

public class GymPackageConsoleUI {
    private final IGymPackageService gymPackageService;
    public GymPackageConsoleUI(IGymPackageService gymPackageService){
        this.gymPackageService = gymPackageService;
    }
    public void startGymPackageMenu() {
        boolean running = true;
        while (running) {
            printGymPackageMenu();
            int choice = ReadRequiredInput.readIntInput();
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

    private void handleCreateGymPackage(){
        String name = ReadRequiredInput.readRequiredString("Gym Package name");
        int durationMonths = ReadRequiredInput.readNonNegativeInt("duration months");
        double price = ReadRequiredInput.readNonNegativeDouble("price");
        try {
            gymPackageService.createGymPackage(name, durationMonths, price);
        } catch (Exception e) {
            System.out.printf("ERROR: " + e.toString());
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
        String id = ReadRequiredInput.readRequiredString("Gym Package ID to delete: ");
        try {
            gymPackageService.deleteGymPackage(id);
        } catch (Exception e){
            System.out.println("ERROR: " + e.toString());
        }
    }
    private void handleCheckoutGymPackage(){
        String id = ReadRequiredInput.readRequiredString("Gym Package ID: ");
        try{
            gymPackageService.getGymPackageById(id);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.toString());
        }
    }
    private void handleUpdateGymPackage(){
        String id = ReadRequiredInput.readRequiredString("Gym Package ID to update: ");
        try{
            String name = ReadRequiredInput.readRequiredString("Gym Package name: ");
            int durationMonths = ReadRequiredInput.readNonNegativeInt("duration months");
            double price = ReadRequiredInput.readNonNegativeDouble("price");
            gymPackageService.updateGymPackage(id, name, durationMonths, price);
        } catch (Exception e){
            System.out.println("ERROR: " + e.toString());
        }
    }

    public void seedGymPackageData() {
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
}
