package org.example;
import java.util.*;

public class StudentRepository implements Repository<String, Integer> {

    private Map<Integer, String> students = new HashMap<>();
    private Set<String> names = new HashSet<>();

    @Override
    public void save(Integer id, String name) {

        if (id == null || id <= 0) {
            System.out.println("Error: Invalid Student ID");
            return;
        }

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Error: Student name cannot be empty");
            return;
        }

        if (students.containsKey(id)) {
            System.out.println("Error: Student ID already exists");
            return;
        }

        students.put(id, name);
        names.add(name);

        System.out.println("Student added successfully");
    }

    @Override
    public String findById(Integer id) {
        return students.get(id);
    }

    @Override
    public boolean delete(Integer id) {
        String name = students.remove(id);

        if (name != null) {
            names.remove(name);
            return true;
        }

        return false;
    }

    public void displayStudents() {
        List<String> sortedList = new ArrayList<>(students.values());
        Collections.sort(sortedList);

        System.out.println("Students in Alphabetical Order:");

        for (String name : sortedList) {
            System.out.println(name);
        }
    }

    public void displayUniqueNames() {
        System.out.println("Unique Student Names: " + names);
    }
}
