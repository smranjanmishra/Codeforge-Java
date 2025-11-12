package com.CollectionFramework.Collection.List;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentListHandler {
    public static void main(String[] args) {

        ArrayList<Student> arrayList = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("1. Add Student, 2. Read Students, 3. Exit");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter student id, name, marks");
                    int id = sc.nextInt();
                    String name = sc.next();
                    float marks = sc.nextFloat();
                    Student student = new Student(id, name, marks);
                    arrayList.add(student);
                    break;

                case 2:
                    System.out.println("Student List:");
                    for(Student studentObj : arrayList) {
                        System.out.println("Student id is: " + studentObj.getId() +
                                "\tStudent name is: " + studentObj.getName() +
                                "\tStudent marks is: " + studentObj.getMarks());
                    }
                    break;

                case 3:
                    System.out.println("Exiting");
//                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice! Select from 1, 2 or 3");
            }
        }
    }
}