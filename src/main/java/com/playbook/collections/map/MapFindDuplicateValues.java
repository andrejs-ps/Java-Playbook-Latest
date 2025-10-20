package com.playbook.collections.map;

import java.util.*;

public class MapFindDuplicateValues {

    void main() {

        Map<Integer, String> map = Map.of(
                1, "Java",
                2, "C#",
                3, "C#",
                4, "JavaScript",
                5, "JavaScript"
        );

        System.out.println(mapHasDuplicates(map));          // yes/no

        System.out.println(collectDuplicateValues(map));    // collect

    }


    public static <K, V> boolean mapHasDuplicates(Map<K, V> map) {
        Collection<V> valuesList = map.values();
        var valuesSet = new HashSet<>(valuesList);
        return valuesList.size() != valuesSet.size();
    }


    private static <K, V> List<V> collectDuplicateValues(Map<K, V> map) {
        return map.values().stream()
                .filter(value -> Collections.frequency(map.values(), value) > 1)
                .distinct()
                .toList();
    }
}
