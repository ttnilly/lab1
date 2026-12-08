import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Считает статистику по списку адресов.
 * Используются HashMap - они работают намного быстрее, чем поиск по списку.
 */
public class StatisticsCalculator {
    private static final int MAX_FLOOR = 5;

    public Statistics calculate(List<Address> addresses) {
        // 1. Считаем, сколько раз встретился каждый адрес
        Map<Address, Integer> counts = new HashMap<>();
        for (Address address : addresses) {
            counts.merge(address, 1, Integer::sum);
        }

        // 2. Оставляем только повторяющиеся адреса
        Map<Address, Integer> duplicates = new HashMap<>();
        for (Map.Entry<Address, Integer> entry : counts.entrySet()) {
            if (entry.getValue() > 1) {
                duplicates.put(entry.getKey(), entry.getValue());
            }
        }

        // 3. Считаем здания по этажности в каждом городе.
        //    Каждое здание (уникальный адрес) считаем один раз.
        //    TreeMap нужен, чтобы города выводились по алфавиту.
        Map<String, int[]> floorsByCity = new TreeMap<>();
        for (Address address : counts.keySet()) {
            int floor = address.getFloor();
            if (floor < 1 || floor > MAX_FLOOR) {
                continue; // нас интересуют только 1-5 этажей
            }
            int[] floors = floorsByCity.computeIfAbsent(address.getCity(), city -> new int[MAX_FLOOR]);
            floors[floor - 1]++;
        }

        return new Statistics(duplicates, floorsByCity);
    }
}