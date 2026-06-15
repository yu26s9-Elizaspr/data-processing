package com.pluralsight.loops;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();
        people.add(new Person("Maya", "Johnson", 28));
        people.add(new Person("Chris", "Smith", 34));
        people.add(new Person("Ava", "Brown", 22));
        people.add(new Person("Noah", "Davis", 41));
        people.add(new Person("Olivia", "Wilson", 19));
        people.add(new Person("Liam", "Moore", 55));
        people.add(new Person("Sophia", "Taylor", 37));
        people.add(new Person("Ethan", "Anderson", 44));
        people.add(new Person("Isabella", "Thomas", 31));
        people.add(new Person("James", "Jackson", 26));

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a first or last name to search: ");
        String search = scanner.nextLine().trim();

        List<Person> matches = new ArrayList<>();
        for (Person person : people) {
            if (person.getFirstName().equalsIgnoreCase(search) || person.getLastName().equalsIgnoreCase(search)) {
                matches.add(person);
            }
        }

        System.out.println("Matches:");
        for (Person person : matches) System.out.println(person);

        int totalAge = 0;
        Person oldest = people.get(0);
        Person youngest = people.get(0);

        for (Person person : people) {
            totalAge += person.getAge();
            if (person.getAge() > oldest.getAge()) oldest = person;
            if (person.getAge() < youngest.getAge()) youngest = person;
        }

        double averageAge = (double) totalAge / people.size();
        System.out.printf("Average age: %.1f%n", averageAge);
        System.out.println("Oldest: " + oldest);
        System.out.println("Youngest: " + youngest);
    }
}
