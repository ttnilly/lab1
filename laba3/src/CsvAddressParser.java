import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Читает справочник в формате CSV.
 * Формат строки: "город";"улица";дом;этаж (разделитель - точка с запятой).
 */
public class CsvAddressParser implements AddressParser {

    @Override
    public List<Address> parse(String path) throws IOException {
        List<Address> addresses = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(Paths.get(path), StandardCharsets.UTF_8)) {
            reader.readLine(); // первая строка - заголовок, пропускаем

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                addresses.add(parseLine(line));
            }
        }
        return addresses;
    }

    private Address parseLine(String line) {
        String[] parts = line.split(";");
        if (parts.length != 4) {
            throw new IllegalArgumentException("Неверная строка CSV: " + line);
        }
        String city = removeQuotes(parts[0]);
        String street = removeQuotes(parts[1]);
        int house = Integer.parseInt(parts[2].trim());
        int floor = Integer.parseInt(parts[3].trim());
        return new Address(city, street, house, floor);
    }

    private String removeQuotes(String text) {
        return text.trim().replace("\"", "");
    }
}