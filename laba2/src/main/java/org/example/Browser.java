
package org.example;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;

public class Browser {

    public void openArticle(int pageId) throws IOException {

        if (!Desktop.isDesktopSupported()) {
            throw new IOException(
                    "Открытие браузера не поддерживается."
            );
        }

        Desktop desktop = Desktop.getDesktop();

        if (!desktop.isSupported(Desktop.Action.BROWSE)) {
            throw new IOException(
                    "Открытие ссылок не поддерживается."
            );
        }

        String url = "https://ru.wikipedia.org/w/index.php?curid="
                + pageId;

        desktop.browse(URI.create(url));
    }
}
