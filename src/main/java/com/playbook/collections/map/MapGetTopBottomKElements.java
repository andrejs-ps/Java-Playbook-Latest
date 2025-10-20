package com.playbook.collections.map;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class MapGetTopBottomKElements {

    public static void main(String[] args) {

        // input: 2=a,3=c,1=b,4=d

        // HashMap: no order
        // LinkedHashMap: as inserted
        // TreeMap: natural sorting by key: 1=,2=,3=,4=
        Map<Integer, String> mapOne = Map.of(
                20, "Java",
                30, "C#",
                10, "JavaScript",
                40, "Python");
        System.out.println("HashMap:" + mapOne);
        System.out.println("TreeMap: " + new TreeMap<>(mapOne));


        // 1) Sort 2) Slice from top/bottom (iterate from start and end)
        int k = 3;
        String csvData = """
                HR,42000
                Marketing,78000
                Engineering,150000
                Finance,65000
                IT,90000
                Operations,55000
                Whatever,55000
                """;

        // [Number -> List[num1, num2]]
        // [55000 -> List[Operations, Whatever]]

        // 1) Change Map definition
        TreeMap<Double, String> sortedMap = new TreeMap<>();

        csvData.lines()
                .forEach(line -> {
                    String[] parts = line.split(",");
                    String name = parts[0].strip();
                    double number = Double.parseDouble(parts[1].strip());

                    // change this line
                    sortedMap.put(number, name);
                });

        System.out.println("\n Sorted Map: " + sortedMap);
        int bCount = 0;
        for (Map.Entry<Double, String> entry : sortedMap.descendingMap().entrySet()) {
            System.out.println(entry.getValue() + " = " + entry.getKey());
            if (++bCount >= k) break;
        }

        System.out.println("\n Streams Way: ");
        sortedMap.descendingMap().entrySet().stream()
                .limit(k)
                .forEach(entry ->
                        System.out.println(entry.getValue() + " = " + entry.getKey())
                );


        // [55000 -> List[Operations, Whatever]]
        TreeMap<Double, List<String>> sortedMap2 = new TreeMap<>();

        csvData.lines()
                .forEach(line -> {
                    String[] parts = line.split(",");
                    String name = parts[0].strip();
                    double number = Double.parseDouble(parts[1].strip());

                    // change this line
                    sortedMap2.computeIfAbsent(number, v1 -> new ArrayList<>()).add(name);
                });

        System.out.println("\n Sorted Map 2: " + sortedMap2);

    }
}
