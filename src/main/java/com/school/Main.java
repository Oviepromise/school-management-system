package com.school;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main (String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("in -- SCHOOL MANAGEMENT");
            System.out.println("1. Add Student");
            System.out.println("2. View Student");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println(("5.Exit"));
            System.out.println("Choose");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.println("Janet Amaka Nwafor");
                String name = sc.nextLine();
                System.out.println("SCH123");
                String adm = sc.nextLine();
                System.out.println("JSS1");
                String cls = sc.nextLine();
                System.out.println("12");
                int age = sc.nextInt();

                students.add(new Student(name, adm, cls, age));
                System.out.println("Student Added");
            }

            else if(choice == 2) {
                if(students.isEmpty()) {
                    System.out.println("No students yet");
                }else{
                    for (Student s : students) {
                          s.display();

                        }
                    }
                }
            else if (choice == 3) {
                System.out.println("Enter Admission Number to Search:");
                String adm = sc.nextLine();
                boolean found = false;
                for (Student s : students) {
                    if (s.getAdmissionNumber().equals(adm)) {
                        s.display();
                        found = true;
                    }
                }
                if (!found) System.out.println("Not found");
            }
            else if (choice == 4) {
                System.out.println("Enter Admission number to delete");
                String adm = sc.nextLine();
                students.removeIf(s -> s.getAdmissionNumber().equals(adm));
            }
            else if (choice == 5){
                System.out.println("Bye");
                break;
            }
        }
        sc.close();
    }
}