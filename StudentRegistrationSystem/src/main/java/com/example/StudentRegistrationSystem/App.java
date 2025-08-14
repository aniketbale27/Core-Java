package com.example.StudentRegistrationSystem;

import java.util.List;
import java.util.Scanner ;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
    	Scanner sc = new Scanner ( System.in ) ;
    	  Session session = null;
	        Transaction tx= null;
        System.out.println("Hello");      
        
        Configuration cfg= new Configuration();        
        cfg.configure("hibernate.cfg.xml");        
        SessionFactory factory = cfg.buildSessionFactory();
        
        
        RegistrationSystem st = new RegistrationSystem();
        boolean a = true ;
        
        while ( a ) {
        	System.out.println("\n--------- Welcome To Student Registration System ---------");    
        	System.out.println("1. Add New Student ");    
        	System.out.println("2. View All Student ");    
        	System.out.println("3. Delete Student ");    
        	System.out.println("4. Exit ");
        	 System.out.println(); 
        	
        	System.out.print("Enter Your Choice :");
        	int choice = sc.nextInt() ;
        	
        	switch ( choice ) {
        	
        	case 1 :
        		 System.out.println("1. Add New Student :");
        		 
        		 System.out.print("Student Id :");
        		 int id = sc.nextInt() ; 
        		 sc.nextLine() ;
        		 System.out.print("Student Name :");
        		 String name = sc.nextLine() ;
        		 System.out.print("Email :");
        		 String email = sc.nextLine() ;
        		 System.out.print("Course :");
        		 String course = sc.nextLine();
  
        	     st.setId(id);
        	     st.setName(name);
        	     st.setEmail(email);
        	     st.setCourse(course);
        	     System.out.println(st);
        	     session = factory.openSession();
        	     tx=session.beginTransaction();
        	     session.save(st);
        	     tx.commit();
        	     session.close();
        	     
        	     break ;
        	     
        	case 2:
        	    session = factory.openSession();
        	    List<RegistrationSystem> students = session.createQuery("from RegistrationSystem", RegistrationSystem.class).list();
        	    for (RegistrationSystem s : students) {
        	        System.out.println(s);
        	    }
        	    session.close();
        	    break;

        		
        	case 3:
        	    System.out.println("3. Delete Student:");

        	    System.out.print("Student Id: ");
        	    int student_id = sc.nextInt();

        	    session = factory.openSession();
        	    tx = session.beginTransaction();

        	    RegistrationSystem studentToDelete = session.get(RegistrationSystem.class, student_id);

        	    if (studentToDelete != null) {
        	        session.delete(studentToDelete);
        	        tx.commit();
        	        System.out.println("Student deleted successfully.");
        	    } else {
        	        System.out.println("Student not found with ID: " + student_id);
        	        tx.rollback();
        	    }

        	    session.close();
        	    break;

        	case 4 :
        		System.out.println("Exiting ............");
        		a = false ;
        		break ;
        		
        		
        	default :
        		System.out.println("Invalid Input !") ;
        		break ;
        		 
        	}
        }
    } 
}
