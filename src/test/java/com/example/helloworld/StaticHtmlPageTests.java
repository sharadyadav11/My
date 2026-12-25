package com.example.helloworld;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;

class StaticHtmlPageTests {

    private final Path page = Path.of("index.html");

    @Test
    void ac001_pageUsesHtml5AndLoadsAsStaticFile() throws Exception {
        assertTrue(Files.isRegularFile(page), "index.html must exist");

        String html = Files.readString(page, StandardCharsets.UTF_8);

        assertTrue(html.startsWith("<!DOCTYPE html>"), "index.html must declare HTML5");
        assertTrue(html.contains("<meta charset=\"UTF-8\">"), "index.html must use UTF-8");
    }

    @Test
    void ac002_messageIsAnH1WithExactText() throws Exception {
        String html = Files.readString(page, StandardCharsets.UTF_8);

        assertTrue(html.matches("(?s).*<h1>\\s*Hello Zerovity\\s*</h1>.*"),
                "the page must display the exact text in an H1");
    }

    @Test
    void ac003_messageIsCenteredHorizontallyAndVertically() throws Exception {
        String html = Files.readString(page, StandardCharsets.UTF_8);

        assertTrue(html.contains("display: flex"), "body must use flex layout");
        assertTrue(html.contains("justify-content: center"), "body must center horizontally");
        assertTrue(html.contains("align-items: center"), "body must center vertically");
        assertTrue(html.contains("min-height: 100vh"), "body must fill the viewport");
    }

    @Test
    void ac004_modernBrowserStandardsWithoutExternalDependencies() throws Exception {
        String html = Files.readString(page, StandardCharsets.UTF_8);

        assertTrue(html.contains("<meta name=\"viewport\""), "page must include a responsive viewport");
        assertTrue(html.contains("<title>Hello Zerovity</title>"), "page must have the required title");
        assertTrue(!html.contains("<script"), "page must not require JavaScript");
        assertTrue(html.contains("display: flex"), "page must use CSS flexbox supported by modern browsers");
        assertTrue(!html.contains("-webkit-"), "page must not rely on browser-specific prefixes");
        assertTrue(!html.matches("(?s).*<(?:link|iframe)[^>]+https?://.*"),
                "page must not require external resources");
    }
}
