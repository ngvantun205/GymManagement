package service;

import model.GymPackage;

import java.util.List;


public interface IGymPackageService     {
    void createGymPackage(String name, int durationMonts, double price) throws Exception;
    List<GymPackage> readAllGymPackage();
    GymPackage getGymPackageById(String id) throws Exception;
    void updateGymPackage(String id, String name, int durationMonths, double price) throws Exception;
    void deleteGymPackage(String id) throws Exception;

}
