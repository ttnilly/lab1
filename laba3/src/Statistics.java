import java.util.Map;

/**
 * Результат подсчёта: просто хранит готовые данные для вывода.
 */
public class Statistics {
    private final Map<Address, Integer> duplicates;   // адрес -> сколько раз встретился
    private final Map<String, int[]> floorsByCity;    // город -> [1 этаж, 2, 3, 4, 5]

    public Statistics(Map<Address, Integer> duplicates, Map<String, int[]> floorsByCity) {
        this.duplicates = duplicates;
        this.floorsByCity = floorsByCity;
    }

    public Map<Address, Integer> getDuplicates() {
        return duplicates;
    }

    public Map<String, int[]> getFloorsByCity() {
        return floorsByCity;
    }
}