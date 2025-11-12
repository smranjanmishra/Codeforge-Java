package com.DaywiseCode.Week2.Day7.StreamsApi;

import java.util.ArrayList;
import java.util.List;

public class StreamFilterForEach {
    public static void main(String[] args) {
        List<String> memberNames = new ArrayList<>();

        memberNames.add("Amitabh");
        memberNames.add("Shekhar");
        memberNames.add("Aman");
        memberNames.add("Rahul");
        memberNames.add("Shahrukh");
        memberNames.add("Salman");
        memberNames.add("Yana");
        memberNames.add("Lokesh");

        // filter, iterate and display
        memberNames.stream()
                .filter((String s) -> s.startsWith("A"))
                .forEach(System.out::println); // method reference
        // map() method converts each element in the stream into the another object
            memberNames
                    .stream()
                    .filter((String s) -> s.startsWith("A"))
                    .map(String::toUpperCase)
                    .forEach(System.out::println);
    }
}
