package com.example.LibraryBookManagementSystem;

import java.util.Arrays;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();

        Book book = new Book();
        book.setTitle("Man Me He Vishwas");
        book.setAuthor("Rachit Ugalkar");
        book.setIsAvailable(true);

        Library library = new Library();
        library.setName("VPKBIET");
        library.setLocation("Baramati");

        book.setLibrary(library);
        library.setBook(Arrays.asList(book));

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        session.persist(library); 
        tx.commit();
        session.close();

        System.out.println("Data saved successfully!");
    }
}
