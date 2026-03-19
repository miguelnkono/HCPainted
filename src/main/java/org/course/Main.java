package org.course;

import org.course.parsers.HTMLParser;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {
    static void main(String[] args) throws IOException {

        if (args.length == 1) {
            if (Path.of(args[0]).toFile().exists()) {
                if (Path.of(args[0]).getFileName().toString().endsWith(".html")) {
                    parse(args[0]);
                    System.exit(0);
                } else {
                    System.err.println("Wrong file submitted");
                    System.exit(1);
                }
            } else {
                System.err.println("Error: File " + args[0] + " does not exist");
                System.exit(1);
            }
        } else {
            System.err.println("Should provide a HTML file to parse");
            System.exit(65);
        }
    }

    private static void parse(String html_source) throws IOException {
        byte[] bytes = Files.readAllBytes(Paths.get(html_source));
        HTMLParser.parse(new String(bytes, Charset.defaultCharset()));
    }
}
