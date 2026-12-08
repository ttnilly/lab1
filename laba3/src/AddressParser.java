import java.util.List;

/**
 * Общий контракт для всех парсеров справочника.
 * Остальной код работает только с этим интерфейсом и не знает,
 * какой именно формат файла (CSV или XML) сейчас читается.
 */
public interface AddressParser {

    /**
     * Читает файл и возвращает список адресов.
     *
     * @param path путь до файла
     * @throws Exception если файл не найден или имеет неверный формат
     */
    List<Address> parse(String path) throws Exception;
}