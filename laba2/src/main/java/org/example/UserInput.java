
package org.example;

import java.util.Scanner;

public class UserInput {

    private final Scanner scanner = new Scanner(System.in);

    public String getSearchQuery() {
        String query;

        do {
            System.out.print("Введите поисковый запрос: ");
            query = scanner.nextLine().trim();

            if (query.isEmpty()) {
                System.out.println("Запрос не может быть пустым!");
            }

        } while (query.isEmpty());

        return query;
    }

    public int getArticleNumber(int maxNumber) {
        while (true) {
            System.out.print("Выберите номер статьи: ");
            String input = scanner.nextLine().trim();

            try {
                int number = Integer.parseInt(input);

                if (number >= 1 && number <= maxNumber) {
                    return number;
                }

                System.out.println("Введите число от 1 до " + maxNumber);

            } catch (NumberFormatException e) {
                System.out.println("Пожалуйста, введите целое число.");
            }
        }
    }
}
