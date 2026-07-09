package service;

import model.Member;
import model.NormalMember;
import model.VipMember;
import repository.IRepository;
import util.FileHandler;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class MemberServiceImpl implements IMemberService{
    private final Path memberFilePath;
    private final IRepository<Member, String> memberRepository;
    public MemberServiceImpl(IRepository<Member, String> memberRepository, Path memberFilePath){
        this.memberRepository = memberRepository;
        this.memberFilePath = memberFilePath;
        try{
            loadMemberFromFile();
        } catch (Exception e){
            System.err.println("Không thể tải dữ liệu lên từ file csv! Thử lại sau! ERROR: " + e);
        }
    }
    @Override
    public void createMember(String name, String phone, String email, double discountRate) throws Exception {
            Member newMember = new VipMember(UUID.randomUUID().toString(), name, phone, email, LocalDate.now(), discountRate);
            memberRepository.create(newMember);
            persistMemberToFile(newMember.getId());
    }
    public void createMember(String name, String phone, String email) throws Exception {
        Member newMember = new NormalMember(UUID.randomUUID().toString(), name, phone, email, LocalDate.now());
        memberRepository.create(newMember);
        persistMemberToFile(newMember.getId());
    }
    @Override
    public List<Member> readAllMember() {
        return memberRepository.readAll();
    }

    @Override
    public Member checkoutMember(String id) throws Exception {
       return memberRepository.readById(id);
    }

    @Override
    public void updateMember(String id, String name, String phone, String email) throws Exception {
        var member = memberRepository.readById(id);
        memberRepository.update(id, new NormalMember(id, name, phone, email, member.getJoinDate()) );
    }

    @Override
    public void updateMember(String id, String name, String phone, String email, double discountRate) throws Exception {
        var member = memberRepository.readById(id);
        memberRepository.update(id, new VipMember(id, name, phone, email, member.getJoinDate(), discountRate));
        persistMemberToFile(id);
    }
    @Override
    public void deleteMember(String id) throws Exception {
        memberRepository.delete(id);
        persistMemberToFile(id);
    }
    private void persistMemberToFile(String memberId) throws Exception{
        if(memberFilePath == null)
            return;

        try {
            FileHandler.writeToCsvFile(memberFilePath, memberRepository.readAll(), this::serializeMemberForCsv);
        } catch (IOException ioException) {
            memberRepository.delete(memberId);
            throw new IOException("Failed to persist member to file: " + memberFilePath, ioException);

        }
    }
    private String serializeMemberForCsv(Member createdMember){
        if(createdMember instanceof NormalMember normalMember){
            return String.join(",",
                    "NormalMember",
                    FileHandler.csvEscape(normalMember.getId()),
                    FileHandler.csvEscape(normalMember.getName()),
                    String.valueOf(normalMember.getPhone()),
                    String.valueOf(normalMember.getEmail()),
                    String.valueOf(normalMember.getJoinDate()));
        }
        else if (createdMember instanceof VipMember vipMember){
            return String.join(",",
                    "VIPMember",
                    FileHandler.csvEscape(vipMember.getId()),
                    FileHandler.csvEscape(vipMember.getName()),
                    String.valueOf(vipMember.getPhone()),
                    String.valueOf(vipMember.getEmail()),
                    String.valueOf(vipMember.getJoinDate()),
                    String.valueOf(vipMember.getDiscountRate()));
        }
         return String.join(",",
                    "Member",
                    FileHandler.csvEscape(createdMember.getId()),
                    FileHandler.csvEscape(createdMember.getName()),
                    String.valueOf(createdMember.getPhone()),
                    String.valueOf(createdMember.getEmail()),
                    String.valueOf(createdMember.getJoinDate()));
    }
    private void loadMemberFromFile() throws IOException, Exception{
        if(memberFilePath == null || Files.notExists(memberFilePath))
            return;

        List<Member> members = FileHandler.readTextFromCsvFile(memberFilePath, this:: deserializeCsvToMember);

        for(var member : members)   {
            if(member != null)
                memberRepository.create(member);
        }
    }
    private Member deserializeCsvToMember(String csvLine) {
        if (csvLine == null || csvLine.trim().isEmpty()) {
            return null;
        }

        String[] tokens = FileHandler.parseCsvLine(csvLine);

        if (tokens.length < 6) {
            return null;
        }

        String id = tokens[1];
        String name = tokens[2];
        String phone = tokens[3];
        String email = tokens[4];
        LocalDate joinDate = LocalDate.parse(tokens[5]);

        if (tokens.length < 7 || tokens[6] == null || tokens[6].trim().isEmpty()) {
            return new NormalMember(id, name, phone, email, joinDate);
        } else {
            return new VipMember(id, name, phone, email, joinDate, Double.parseDouble(tokens[6]));
        }
    }
}
