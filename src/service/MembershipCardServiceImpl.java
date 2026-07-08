package service;

import model.MembershipCard;
import repository.GenericRepository;
import repository.IRepository;

import java.time.LocalDate;
import java.util.List;

public class MembershipCardServiceImpl implements IMembershipCardService{
    private final IRepository<MembershipCard, String> membershipCardRepository;
    public MembershipCardServiceImpl(IRepository<MembershipCard, String> membershipCardRepository){
        this.membershipCardRepository = membershipCardRepository;
    }
    @Override
    public void createMembershipCard(String memberId, String gymPackageId, LocalDate startDate, LocalDate endDate) throws Exception {
        membershipCardRepository.create(new MembershipCard(memberId, gymPackageId, startDate, endDate));
    }

    @Override
    public List<MembershipCard> readAllMembershipCard() {
        return membershipCardRepository.readAll();
    }

    @Override
    public MembershipCard getMembershipCardById(String id) throws Exception {
        return membershipCardRepository.readById(id);
    }

    @Override
    public void updateMembershipCard(String id, MembershipCard membershipCard) throws Exception {
        membershipCardRepository.update(id, membershipCard);
    }

    @Override
    public void deleteMembershipCard(String id) throws Exception {
        membershipCardRepository.delete(id);
    }
}
