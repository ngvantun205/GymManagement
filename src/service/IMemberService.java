package service;

import model.Member;

import java.time.LocalDate;
import java.util.List;

public interface IMemberService {
    void createMember(String name, String phone, String email, double discountRate) throws Exception;
    void createMember(String name, String phone, String email) throws Exception;
    List<Member> readAllMember();
    Member checkoutMember(String id) throws Exception;
    void updateMember(String id, String name, String phone, String email) throws Exception;
    void updateMember(String id, String name, String phone, String email, double discountRate) throws Exception;
    void deleteMember(String id) throws Exception;
}