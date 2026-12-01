
package org.example;

import java.util.List;

public class ResultPrinter {

    public void printResults(List<SearchResult> results) {

        if (results.isEmpty()) {
            System.out.println("По вашему запросу ничего не найдено.");
            return;
        }

        System.out.println("\nРезультаты поиска:\n");

        for (int i = 0; i < results.size(); i++) {
            SearchResult result = results.get(i);

            System.out.println((i + 1) + ". " + result.getTitle());

            String description = result.getSnippet()
                    .replaceAll("<[^>]*>", "")
                    .replaceAll("&quot;", "\"")
                    .replaceAll("&amp;", "&")
                    .replaceAll("&lt;", "<")
                    .replaceAll("&gt;", ">");

            if (!description.isBlank()) {
                System.out.println("   " + description);
            }

            System.out.println();
        }
    }
}
