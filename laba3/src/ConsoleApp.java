import java.nio.file.NoSuchFileException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Взаимодействие с пользователем: ввод пути, запуск обработки, вывод результата.
 */
public class ConsoleApp {
    private static final String EXIT_COMMAND = "exit";

    private final ParserFactory parserFactory = new ParserFactory();
    private final StatisticsCalculator calculator = new StatisticsCalculator();

    public void run() {
        Scanner scanner = new Scanner(System.in, "UTF-8");

        while (true) {
            System.out.println();
            System.out.println("Введите путь до файла (.csv или .xml) или '" + EXIT_COMMAND + "' для выхода:");

            if (!scanner.hasNextLine()) {
                break; // Ctrl+D / Ctrl+Z - тоже выход
            }
            String input = scanner.nextLine().trim().replace("\"", "");

            if (input.equalsIgnoreCase(EXIT_COMMAND)) {
                break;
            }
            if (input.isEmpty()) {
                continue;
            }
            processFile(input);
        }
        System.out.println("Работа завершена.");
    }

    private void processFile(String path) {
        try {
            long start = System.currentTimeMillis();

            AddressParser parser = parserFactory.createParser(path);
            List<Address> addresses = parser.parse(path);
            Statistics statistics = calculator.calculate(addresses);

            long time = System.currentTimeMillis() - start;

            printStatistics(statistics);
            System.out.println("Время обработки файла: " + time + " мс");
        } catch (NoSuchFileException e) {
            System.out.println("Ошибка: файл не найден: " + e.getMessage());
        } catch (Exception e) {
            // Любая ошибка не должна ронять программу
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void printStatistics(Statistics statistics) {
        System.out.println();
        System.out.println("Дублирующиеся записи");
        if (statistics.getDuplicates().isEmpty()) {
            System.out.println("Дубликатов нет");
        }
        for (Map.Entry<Address, Integer> entry : statistics.getDuplicates().entrySet()) {
            System.out.println(entry.getKey() + " - повторений: " + entry.getValue());
        }

        System.out.println();
        System.out.println("Количество зданий по этажности");
        for (Map.Entry<String, int[]> entry : statistics.getFloorsByCity().entrySet()) {
            int[] f = entry.getValue();
            System.out.println(entry.getKey() + ": 1 эт. - " + f[0] + ", 2 эт. - " + f[1]
                    + ", 3 эт. - " + f[2] + ", 4 эт. - " + f[3] + ", 5 эт. - " + f[4]);
        }
        System.out.println();
    }
}