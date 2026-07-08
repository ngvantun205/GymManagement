package GymManagement;

import model.GymPackage;
import model.MembershipCard;
import repository.GenericRepository;
import repository.IRepository;
import service.GymPackageServiceImpl;
import service.IGymPackageService;
import service.IMembershipCardService;
import service.MembershipCardServiceImpl;
import ui.ConsoleUI;

public class Main{
    public static void main(String[] args){
        IRepository<GymPackage, String> gymPackageRepository = new GenericRepository<GymPackage, String>() {
            @Override
            protected String getId(GymPackage entity) {
                return entity.getId();
            }
        };
        IRepository<MembershipCard, String> membershipCardRepository = new GenericRepository<MembershipCard, String>() {
            @Override
            protected String getId(MembershipCard entity) {
                return entity.getId();
            }
        };

        IGymPackageService gymPackageService = new GymPackageServiceImpl(gymPackageRepository);
        IMembershipCardService membershipCardService = new MembershipCardServiceImpl(membershipCardRepository);

        ConsoleUI ui = new ConsoleUI(gymPackageService, membershipCardService   );
        ui.start();
    }
}
