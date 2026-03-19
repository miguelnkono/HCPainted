package org.course.parsers;

import java.util.stream.Stream;

// This is the HTML parser, it is going to parse every HTML elements supported by the library;
public class HTMLParser {

    /**
     * Parses an HTML source content and produce the HTML DOM.
     * @param html_source represent the HTML source
     * */
    public static void parse(String html_source) {
        Stream.of(html_source.split("\n"))
                .filter(line -> !line.isBlank())
                .forEach(System.out::println);
    }

    /**
     * Scanner the entire HTML source code
     * */
    private static void scan() {}

}
