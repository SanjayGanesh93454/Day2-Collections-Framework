package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentRepository repo = new StudentRepository();

        repo.save(101, "Sanjay");
        repo.save(102, "Arun");
        repo.save(103, "Kumar");

        System.out.println("\nEnter Student ID:");
        String input = sc.nextLine();

        try {
            int id = Integer.parseInt(input);

            String name = repo.findById(id);

            if (name != null) {
                System.out.println("Student Found: " + name);
            } else {
                System.out.println("Error: Student not found");
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: Enter a valid numeric ID");
        }

        repo.displayStudents();
        repo.displayUniqueNames();

        sc.close();
    }
}