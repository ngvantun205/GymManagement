package service;

import model.MembershipCard;

import java.time.LocalDate;
import java.util.List;

public interface IMembershipCardService {
    void createMembershipCard(String memberId, String gymPackageId, LocalDate startDate, LocalDate endDate) throws Exception;
    List<MembershipCard> readAllMembershipCard();
    MembershipCard getMembershipCardById(String id) throws Exception;
    void updateMembershipCard(String id, String memberId, String gymPackageId, LocalDate startDate, LocalDate endDate, boolean isActive) throws Exception;
    void deleteMembershipCard(String id) throws Exception;
    List<MembershipCard> readActiveMembershipCard();
    void activeOrDeactivateMembershipCard(String id) throws Exception;
}
