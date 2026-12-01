
package org.example;

import java.util.List;

public class SearchResponse {

    private Query query;

    public List<SearchResult> getResults() {
        if (query == null || query.search == null) {
            return List.of();
        }

        return query.search;
    }

    private static class Query {
        private List<SearchResult> search;
    }
}
