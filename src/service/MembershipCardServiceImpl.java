package service;

import model.MembershipCard;
import repository.GenericRepository;
import repository.IRepository;
import util.FileHandler;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class MembershipCardServiceImpl implements IMembershipCardService{
    private final Path membeshipCardFilePath;
    private final IRepository<MembershipCard, String> membershipCardRepository;
    public MembershipCardServiceImpl(IRepository<MembershipCard, String> membershipCardRepository, Path membeshipCardFilePath){
        this.membershipCardRepository = membershipCardRepository;
        this.membeshipCardFilePath = membeshipCardFilePath;
    }
    @Override
    public void createMembershipCard(String memberId, String gymPackageId, LocalDate startDate, LocalDate endDate) throws Exception {
        MembershipCard newMembershipCard = new MembershipCard( UUID.randomUUID().toString(),memberId, gymPackageId, startDate, endDate);
        membershipCardRepository.create(newMembershipCard);
        persistMembershipCardToCsv(newMembershipCard);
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
    public void updateMembershipCard(String id, String memberId, String gymPackageId, LocalDate startDate, LocalDate endDate) throws Exception {
        membershipCardRepository.update(id, new MembershipCard(id, memberId, gymPackageId, startDate, endDate));
    }

    @Override
    public void deleteMembershipCard(String id) throws Exception {
        membershipCardRepository.delete(id);
    }
    private void persistMembershipCardToCsv(MembershipCard createdCard) throws Exception{
        if(membeshipCardFilePath == null)
            return;
        try {
            FileHandler.writeToCsvFile(membeshipCardFilePath, membershipCardRepository.readAll(), this::serializeMembershipCardForCsv);
        } catch (IOException ioException){
            membershipCardRepository.delete(createdCard.getId());
            throw new IOException("Failed to persist membership card to file: " + membeshipCardFilePath, ioException);
        }
    }
    private String serializeMembershipCardForCsv(MembershipCard card) {
        return String.join(",",
                "MembershipCard",
                FileHandler.csvEscape(card.getId()),
                FileHandler.csvEscape(card.getMemberId()),
                FileHandler.csvEscape(card.getPackageId()),
                String.valueOf(card.getStartDate()),
                String.valueOf(card.getEndDate()));
    }
}
