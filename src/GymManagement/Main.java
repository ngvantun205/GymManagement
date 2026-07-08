package GymManagement;

import model.GymPackage;
import model.Member;
import model.MembershipCard;
import repository.GenericRepository;
import repository.IRepository;
import service.*;
import ui.ConsoleUI;
import ui.GymPackageConsoleUI;
import ui.MemberConsoleUI;
import ui.MembershipCardConsoleUI;

import java.nio.file.Path;

public class Main{
    public static void main(String[] args){
        Path gymPackageDataFilePath = Path.of("data", "gymPackages.csv");
        Path membershipCardFilePath = Path.of("data", "membershipCards.csv");
        Path memberFilePath = Path.of("data", "members.csv");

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
        IRepository<Member, String> memberRepository = new GenericRepository<Member, String>() {
            @Override
            protected String getId(Member entity) {
                return entity.getId();
            }
        };

        IGymPackageService gymPackageService = new GymPackageServiceImpl(gymPackageRepository, gymPackageDataFilePath);
        IMembershipCardService membershipCardService = new MembershipCardServiceImpl(membershipCardRepository, membershipCardFilePath);
        IMemberService memberService = new MemberServiceImpl(memberRepository, memberFilePath   );

        GymPackageConsoleUI gymPackageConsoleUI = new GymPackageConsoleUI(gymPackageService);
        MembershipCardConsoleUI membershipCardConsoleUI = new MembershipCardConsoleUI(membershipCardService);
        MemberConsoleUI memberConsoleUI= new MemberConsoleUI(memberService);
        ConsoleUI ui = new ConsoleUI(gymPackageConsoleUI, membershipCardConsoleUI, memberConsoleUI);
        ui.start();
    }
}
