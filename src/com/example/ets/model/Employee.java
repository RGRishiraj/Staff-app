package com.example.ets.model;
import java.util.*;

public class Employee {

    static class Staff {
        String id, name, role;
        Staff(String id, String name, String role) {
            this.id = id; this.name = name; this.role = role;
        }
        public String toString() {
            return "ID: " + id + ", Name: " + name + ", Role: " + role;
        }
    }

    static ArrayList<Staff> staffList = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== STAFF MENU =====");
            System.out.println("1. Add Staff\n2. Fetch by ID\n3. Display All\n4. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt(); sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    String id = sc.nextLine();

                    // duplicate check
                    boolean exists = staffList.stream()
                            .anyMatch(s -> s.id.equalsIgnoreCase(id));

                    if (exists) {
                        System.out.println("❌ Staff ID already exists!");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Role: ");
                    String role = sc.nextLine();

                    staffList.add(new Staff(id, name, role));
                    System.out.println("✔ Added Successfully!");
                    break;

                case 2:
                    System.out.print("Enter ID to Fetch: ");
                    String searchId = sc.nextLine();

                    Staff found = staffList.stream()
                            .filter(s -> s.id.equalsIgnoreCase(searchId))
                            .findFirst().orElse(null);

                    System.out.println(found != null ? found : "Not Found!");
                    break;

                case 3:
                    staffList.forEach(System.out::println);
                    break;

                case 4:
                    System.out.println("Exit...");
                    return;

                default:
                    System.out.println("Invalid!");
            }
        }
    }
}