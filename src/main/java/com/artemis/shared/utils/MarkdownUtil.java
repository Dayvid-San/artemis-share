package com.artemis.shared.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.commonmark.node.Node;
import org.commonmark.parser.Parser;
import org.commonmark.renderer.html.HtmlRenderer;


public class MarkdownUtil {
    private static final Parser parser = Parser.builder().build();
    private static final HtmlRenderer renderer = HtmlRenderer.builder().build();

    public static String parseToHtml(String markdown) {
        Node document = parser.parse(markdown);
        return renderer.render(document);
    }

    public static String generateSummary(String markdown) {
        // Simple heuristic: first paragraph or use NLP
        return markdown.lines().limit(5).collect(java.util.stream.Collectors.joining("\n"));
    }

    public static void writeMdFile(String path, String content) throws java.io.IOException {
        java.nio.file.Files.write(java.nio.file.Path.of(path), content.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }

    public static String readMdFile(String path) throws java.io.IOException {
        return java.nio.file.Files.readString(java.nio.file.Path.of(path));
    }
}