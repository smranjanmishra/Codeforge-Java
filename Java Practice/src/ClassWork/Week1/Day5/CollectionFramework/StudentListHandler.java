package ClassWork.Week1.Day5.CollectionFramework;

import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class StudentListHandler {
    public static void main(String[] args) {
        // to add pojo to arraylist

        ArrayList<Student> studentList = new ArrayList<Student>();
        Scanner scnr = new Scanner(System.in);
        int choice ;

        while(true){
            System.out.println("1. Add studnets 2. Read students 3. exit");
            choice = scnr.nextInt();
            scnr.nextLine();
            switch (choice){
                case 1:
                    System.out.println("Enter the sudent id,name,marks");
                    int id = scnr.nextInt();

                    String name = scnr.nextLine();

                    float marks = scnr.nextFloat();

                    Student student = new Student(id,name,marks);

                    // add student object to list
                    studentList.add(student);
                    student = null;
                    break;
                case 2:
                    System.out.println("Student Details!");

//                    Collections.sort(List<Student>studentList);
                    for(Student studentobj : studentList){
                        System.out.println(studentobj.toString());
                    }
                    break;
                case 3:
                    System.out.println("Thanks for using the app");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Please choose correct option");
                    break;
            }

        }
    }
}
