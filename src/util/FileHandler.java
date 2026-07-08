package util;

import model.GymPackage;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class FileHandler {
    public FileHandler(){}

    public static <T> void writeToTextFile(Path path, List<T> data, Function<T, String> serializer) throws IOException {
        Path parent = path.getParent();
        if(parent != null && !Files.notExists(parent)){
            Files.createDirectories(parent);
        }

        List<String> lines = new ArrayList<>();
        for(T item : data ){
            lines.add(serializer.apply(item));
        }
        Files.write(path, lines, StandardCharsets.UTF_8);
    }
    public static <T> List<T> readTextFromFile(Path path, Function<String, T> parser) throws IOException{
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        List<T> result = new ArrayList<>();
        for(String line : lines){
            result.add(parser.apply(line));
        }
        return result;
    }
    public static <T> void writeToCsvFile(Path path, List<T> data, Function<T, String> csvMapper) throws IOException{
        writeToTextFile(path, data, csvMapper);
    }
    public static <T> List<T> readTextFromCsvFile(Path path, Function<String, T> csvParser) throws IOException {
        return readTextFromFile(path, csvParser);
    }

    public static String csvEscape(String value) {
        if (value == null) {
            return "";
        }
        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }

    public static String[] parseCsvLine(String csvLine) {
        List<String> result = new ArrayList<>();
        boolean inQuotes = false;
        StringBuilder currentField = new StringBuilder();

        for (int i = 0; i < csvLine.length(); i++) {
            char c = csvLine.charAt(i);
            if (c == '"') {
                // Nếu gặp 2 dấu ngoặc kép liên tiếp "" (đã được escape từ hàm csvEscape)
                if (inQuotes && i + 1 < csvLine.length() && csvLine.charAt(i + 1) == '"') {
                    currentField.append('"');
                    i++; // Bỏ qua dấu ngoặc kép tiếp theo
                } else {
                    inQuotes = !inQuotes; // Đảo trạng thái đang ở trong/ngoài ngoặc kép
                }
            } else if (c == ',' && !inQuotes) {
                result.add(currentField.toString());
                currentField.setLength(0); // Reset bộ đệm cột mới
            } else {
                currentField.append(c);
            }
        }
        result.add(currentField.toString());
        return result.toArray(new String[0]);
    }
}
