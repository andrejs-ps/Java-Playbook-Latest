package com.playbook.collections.list;

import java.util.*;

import static java.util.Comparator.comparing;
import static java.util.Comparator.nullsLast;

public class SortingAdvanced {

    void main() {

        List<Person> personList = new ArrayList<>(Arrays.asList(
                new Person("Jake", 28),
                new Person("Don", 30),
                new Person("Andy", 40),
                new Person("John", 36),
                new Person("John", 35)
        ));

//        personList.sort(String::compareTo);
//        personList.sort(Person::name);

        personList.sort(Comparator.comparing(Person::age));
        System.out.println("Compared by age: " + personList);

        personList.sort(comparing(Person::name));
        System.out.println("Compared by name: " + personList);


        personList.sort(Comparator.comparing(Person::name).reversed());
        System.out.println("Reversed by name: " + personList);

        personList.sort(comparing(Person::age).thenComparing(Person::name));
        System.out.println("By age then by name: " + personList);

        List<Person> personListWithNulls = new ArrayList<>(Arrays.asList(
                null,
                new Person("Jake", 28),
                new Person("Don", 30),
                new Person("Andy", 40),
                new Person("John", 36),
                new Person("John", 35),
                null
        ));

        personListWithNulls.sort(Comparator.nullsFirst(comparing(Person::name)));
        System.out.println(personListWithNulls);

        personListWithNulls.stream()
                .filter(Objects::nonNull)
                .sorted(Comparator.comparing(Person::age))
                .forEach(System.out::println);

    }

    record Person(String name, int age) {

        @Override
        public String toString() {
            return name + "=" + age;
        }
    }
}
