package org.example;

import java.io.IOException;
import java.util.List;

public class ConsoleApp {

    private final UserInput userInput = new UserInput();
    private final WikipediaClient wikipediaClient = new WikipediaClient();
    private final JsonParser jsonParser = new JsonParser();
    private final ResultPrinter resultPrinter = new ResultPrinter();
    private final Browser browser = new Browser();

    public void run() {
        System.out.println("ПОИСК В ВИКИПЕДИИ\n");

        try {
            // Получение поискового запроса
            String query = userInput.getSearchQuery();

            // Отправка запроса
            String json = wikipediaClient.search(query);

            // Разбор JSON
            SearchResponse response = jsonParser.parse(json);
            List<SearchResult> results = response.getResults();

            // Вывод результатов
            resultPrinter.printResults(results);

            // Выбор и открытие статьи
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