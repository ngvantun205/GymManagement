package service;

import model.GymPackage;
import repository.GenericRepository;
import repository.IRepository;

import java.util.List;

public class GymPackageServiceImpl implements IGymPackageService{
    private final IRepository<GymPackage, String> gymPackageRepository;
    public GymPackageServiceImpl(IRepository<GymPackage, String> gymPackageRepository ){
        this.gymPackageRepository = gymPackageRepository;
    }
    @Override
    public void createGymPackage(String name, int durationMonts, double price) throws Exception {
        gymPackageRepository.create(new GymPackage(name, durationMonts, price));
    }

    @Override
    public List<GymPackage> readAllGymPackage() {
        return gymPackageRepository.readAll();
    }

    @Override
    public GymPackage getGymPackageById(String id) throws Exception {
        return gymPackageRepository.readById(id);
    }

    @Override
    public void updateGymPackage(String id, GymPackage gymPackage) throws Exception{
        gymPackageRepository.update(id, gymPackage);
    }

    @Override
    public void deleteGymPackage(String id) throws Exception {
        gymPackageRepository.delete(id);
    }

    private String serializeGymPackageForCsv(GymPackage gymPackage){
        return String.join(",",
                "Gym Package",
                csvEscape(gymPackage.getId()),
                csvEscape(gymPackage.getName()),
                String.valueOf(gymPackage.getDurationMonths()),
                String.valueOf(gymPackage.getPrice()));
    }
    private String csvEscape(String value) {
        if (value == null) {
            return "";
        }
        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}
