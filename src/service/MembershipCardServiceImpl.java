package service;

import model.GymPackage;
import model.MembershipCard;
import repository.GenericRepository;
import repository.IRepository;
import util.FileHandler;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class MembershipCardServiceImpl implements IMembershipCardService {
    private final Path membeshipCardFilePath;
    private final IRepository<MembershipCard, String> membershipCardRepository;

    public MembershipCardServiceImpl(IRepository<MembershipCard, String> membershipCardRepository, Path membeshipCardFilePath) {
        this.membershipCardRepository = membershipCardRepository;
        this.membeshipCardFilePath = membeshipCardFilePath;

        try {
            loadMembershipCardsFromFile();
        } catch (Exception e) {
            System.err.println("Cảnh báo: Không thể tải dữ liệu ban đầu từ file CSV: " + e.getMessage());
        }
    }

    @Override
    public void createMembershipCard(String memberId, String gymPackageId, LocalDate startDate, LocalDate endDate) throws Exception {
        MembershipCard newMembershipCard = new MembershipCard(UUID.randomUUID().toString(), memberId, gymPackageId, startDate, endDate, true);
        membershipCardRepository.create(newMembershipCard);
        persistMembershipCardToCsv(newMembershipCard.getId());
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
    public void updateMembershipCard(String id, String memberId, String gymPackageId, LocalDate startDate, LocalDate endDate, boolean isActive) throws Exception {
        membershipCardRepository.update(id, new MembershipCard(id, memberId, gymPackageId, startDate, endDate, isActive));
        persistMembershipCardToCsv(id);
    }

    @Override
    public void deleteMembershipCard(String id) throws Exception {
        membershipCardRepository.delete(id);
        persistMembershipCardToCsv(id);
    }

    @Override
    public List<MembershipCard> readActiveMembershipCard() {
        return membershipCardRepository.readAll().stream().filter(m -> m.getIsActive()).toList();
    }

    @Override
    public void activeOrDeactivateMembershipCard(String id) throws Exception{
        var card = getMembershipCardById(id);
        if(card.getIsActive())
            card.setIsActive(false);
        else card.setIsActive(true);
    }

    private void persistMembershipCardToCsv(String id) throws Exception {
        if (membeshipCardFilePath == null)
            return;
        try {
            FileHandler.writeToCsvFile(membeshipCardFilePath, membershipCardRepository.readAll(), this::serializeMembershipCardForCsv);
        } catch (IOException ioException) {
            membershipCardRepository.delete(id);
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
                String.valueOf(card.getEndDate()),
                String.valueOf(card.getIsActive()));
    }

    private void loadMembershipCardsFromFile() throws IOException, Exception {
        if (membeshipCardFilePath == null || Files.notExists(membeshipCardFilePath))
            return;

        List<MembershipCard> membershipCards = FileHandler.readTextFromCsvFile(membeshipCardFilePath, this::deserializeCsvToMembershipCard);

        for (var card : membershipCards) {
            if (card != null)
                membershipCardRepository.create(card);
        }
    }

    private MembershipCard deserializeCsvToMembershipCard(String csvLine) {
        if (csvLine == null || csvLine.trim().isEmpty())
            return null;

        String[] tokens = FileHandler.parseCsvLine(csvLine);

        if (tokens.length < 7)
            return null;

        String id = tokens[1];
        String memberId = tokens[2];
        String packageId = tokens[3];
        LocalDate startDate = LocalDate.parse(tokens[4]);
        LocalDate endDate = LocalDate.parse(tokens[5]);
        boolean isActive = Boolean.parseBoolean(tokens[6]);

        return new MembershipCard(id, memberId, packageId, startDate, endDate, isActive);
    }
}
