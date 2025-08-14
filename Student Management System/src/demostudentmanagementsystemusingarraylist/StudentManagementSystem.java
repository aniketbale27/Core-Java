package demostudentmanagementsystemusingarraylist;

import java.util.AbstractList;
import java.util.LinkedList;
import java.util.Scanner;

public class StudentManagementSystem extends Student {
    public static void main(String[] args) {
        Scanner sc = new Scanner( System.in ) ;
        StudentManagementSystem studentManagementSystem = new StudentManagementSystem() ;
        String admin_Id = "Admin_001" ;
        String admin_Password = "admin@001" ;
        boolean a = true ;

        do {
            System.out.println("/n ------------ Welcome To Student Management System ------------");
            System.out.println("Enter Admin Id : ");
            String admin_id = sc.nextLine() ;
            System.out.println("Enter Password :");
            String admin_password = sc.nextLine() ;

            if ( admin_id.equals(admin_Id) && admin_password.equals(admin_Password)){
                System.out.println("Login Successfully .");

                System.out.println("1. Add Student");
                System.out.println("2. Add Course and Marks to Student");
                System.out.println("3. Display Student Info by ID");
                System.out.println("4. Display All Students");
                System.out.println("5. Generate Grade Report by Student ID");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch ( choice ){
                    case 1 :
                        System.out.println("Student Id :");
                        int student_Id = sc.nextInt() ;
                        System.out.println("Student Name :");
                        String student_Name = sc.nextLine() ;
                        System.out.println("Age :");
                        int student_Age = sc.nextInt();
                        studentManagementSystem.setStudent_Info( student_Id , student_Name , student_Age );
                        studentManagementSystem.display_Student_Info();
                        break;

                    case 2 :
                        System.out.println("Course Name :");
                        String student_Course = sc.nextLine() ;
                        System.out.println("Course Id :");
                        int course_Id = sc.nextInt() ;
                        studentManagementSystem.setStudent_Course(student_Course , course_Id);
                        studentManagementSystem.display_Student_Course();
                        break;

                    case 3 :






                }
            }
        }while (a) ;

    }

}
