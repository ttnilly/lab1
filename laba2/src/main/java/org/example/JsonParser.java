
package org.example;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

public class JsonParser {

    private final Gson gson;

    public JsonParser() {
        gson = new Gson();
    }

    public SearchResponse parse(String json) {
        try {
            return gson.fromJson(json, SearchResponse.class);
        } catch (JsonSyntaxException e) {
            throw new IllegalArgumentException(
                    "Не удалось обработать ответ Википедии.", e
            );
        }
    }
}
