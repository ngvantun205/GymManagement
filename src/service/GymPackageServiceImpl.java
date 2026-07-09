package service;

import model.GymPackage;
import repository.GenericRepository;
import repository.IRepository;
import util.FileHandler;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static util.FileHandler.csvEscape;
import static util.FileHandler.parseCsvLine;

public class GymPackageServiceImpl implements IGymPackageService {
    private final Path gymPackageFilePath;
    private final IRepository<GymPackage, String> gymPackageRepository;

    public GymPackageServiceImpl(IRepository<GymPackage, String> gymPackageRepository, Path gymPackageFilePath) {
        this.gymPackageRepository = gymPackageRepository;
        this.gymPackageFilePath = gymPackageFilePath;
        try {
            loadGymPackagesFromFile();
        } catch (Exception e) {
            System.err.println("Cảnh báo: Không thể tải dữ liệu ban đầu từ file CSV: " + e.getMessage());
        }
    }

    @Override
    public void createGymPackage(String name, int durationMonts, double price) throws Exception {
        String id = UUID.randomUUID().toString();
        GymPackage newPackage = new GymPackage(id, name, durationMonts, price);
        gymPackageRepository.create(newPackage);
        persistGymPackgeToFile(newPackage.getId());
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
    public void updateGymPackage(String id, String name, int durationMonths, double price) throws Exception {
        gymPackageRepository.update(id, new GymPackage(id, name, durationMonths, price));
        persistGymPackgeToFile(id);
    }

    @Override
    public void deleteGymPackage(String id) throws Exception {
        gymPackageRepository.delete(id);
        persistGymPackgeToFile(id);
    }

    private void persistGymPackgeToFile(String gymPackageId) throws Exception {
        if (gymPackageFilePath == null)
            return;
        try {
            FileHandler.writeToCsvFile(gymPackageFilePath, gymPackageRepository.readAll(), this::serializeGymPackageForCsv);
        } catch (IOException ioException) {
            gymPackageRepository.delete(gymPackageId);
            throw new IOException("Failed to persist gym package to file: " + gymPackageFilePath, ioException);
        }
    }

    private String serializeGymPackageForCsv(GymPackage gymPackage) {
        return String.join(",",
                "Gym Package",
                csvEscape(gymPackage.getId()),
                csvEscape(gymPackage.getName()),
                String.valueOf(gymPackage.getDurationMonths()),
                String.valueOf(gymPackage.getPrice()));
    }

    private void loadGymPackagesFromFile() throws IOException, Exception {
        if (gymPackageFilePath == null || Files.notExists(gymPackageFilePath))
            return;

        List<GymPackage> gymPackages = FileHandler.readTextFromCsvFile(gymPackageFilePath, this::deserializeCsvToGymPackage);

        for (var gymPackage : gymPackages) {
            if (gymPackage != null)
                gymPackageRepository.create(gymPackage);
        }
    }

    private GymPackage deserializeCsvToGymPackage(String csvLine) {
        if (csvLine == null || csvLine.trim().isEmpty()) {
            return null;
        }

        String[] tokens = FileHandler.parseCsvLine(csvLine);

        if (tokens.length < 5)
            return null;

        String id = tokens[1];
        String name = tokens[2];
        int durationMonths = Integer.parseInt(tokens[3]);
        double price = Double.parseDouble(tokens[4]);
        return new GymPackage(id, name, durationMonths, price);
    }
}
