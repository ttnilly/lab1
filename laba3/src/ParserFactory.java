/**
 * Выбирает нужный парсер по расширению файла.
 * Чтобы добавить новый формат, достаточно написать новый парсер
 * и добавить одну строку сюда.
 */
public class ParserFactory {

    public AddressParser createParser(String path) {
        String lowerPath = path.toLowerCase();

        if (lowerPath.endsWith(".csv")) {
            return new CsvAddressParser();
        }
        if (lowerPath.endsWith(".xml")) {
            return new XmlAddressParser();
        }
        throw new IllegalArgumentException("Неподдерживаемый формат файла (нужен .csv или .xml)");
    }
}