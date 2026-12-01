
package org.example;

import java.io.IOException;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        UserInput userInput = new UserInput();
        WikipediaClient wikipediaClient = new WikipediaClient();
        JsonParser jsonParser = new JsonParser();
        ResultPrinter resultPrinter = new ResultPrinter();
        Browser browser = new Browser();

        System.out.println("ПОИСК В ВИКИПЕДИИ\n");

        try {
            // Этап 1. Получение запроса
            String query = userInput.getSearchQuery();

            // Этап 2. Отправка запроса
            String json = wikipediaClient.search(query);

            // Этап 3. Разбор JSON
            SearchResponse response = jsonParser.parse(json);

            List<SearchResult> results = response.getResults();

            // Этап 4. Вывод результатов
            resultPrinter.printResults(results);

            // Этап 5. Выбор и открытие статьи
            if (!results.isEmpty()) {
                int number = userInput.getArticleNumber(results.size());

                SearchResult selectedArticle = results.get(number - 1);

                browser.openArticle(selectedArticle.getPageid());

                System.out.println("Статья открыта в браузере!");
            }

        } catch (IOException e) {
            System.out.println("Ошибка сети или браузера: "
                    + e.getMessage());

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Запрос был прерван.");

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка обработки данных: "
                    + e.getMessage());

        }
    }
}
