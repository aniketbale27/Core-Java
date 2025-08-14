package com.example.DoctorsAndHospitalManagementSystem;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.*;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Doctors.class);
        cfg.addAnnotatedClass(Hospitals.class);

        SessionFactory factory = cfg.buildSessionFactory();

        boolean running = true;

        while (running) {
            System.out.println("\n--------- Doctors and Hospitals Management System ---------");
            System.out.println("1. Add New Doctor");
            System.out.println("2. View All Doctors for a Given Hospital");
            System.out.println("3. View All Hospitals Where a Doctor Works");
            System.out.println("4. Exit");
            System.out.print("Enter Your Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: {
                    Session session = factory.openSession();
                    Transaction tx = session.beginTransaction();

                    System.out.print("Enter Doctor Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Specialization: ");
                    String spec = sc.nextLine();

                    Doctors doctor = new Doctors();
                    doctor.setDoctor_name(name);
                    doctor.setSpecailization(spec);

                    List<Hospitals> hospitals = session.createQuery("from Hospitals", Hospitals.class).list();

                    if (hospitals.isEmpty()) {
                        System.out.println("No hospitals found. Please add hospitals first.");
                        tx.rollback();
                        session.close();
                        break;
                    }

                    System.out.println("Available Hospitals:");
                    for (Hospitals h : hospitals) {
                        System.out.println(h.getHospital_id() + ". " + h.getHospital_name() + " (" + h.getHospital_location() + ")");
                    }

                    System.out.print("Enter comma-separated Hospital IDs for this doctor: ");
                    String[] hospitalIds = sc.nextLine().split(",");

                    Set<Hospitals> hospitalSet = new HashSet<>();
                    for (String idStr : hospitalIds) {
                        int id = Integer.parseInt(idStr.trim());
                        Hospitals hospital = session.get(Hospitals.class, id);
                        if (hospital != null) {
                            hospitalSet.add(hospital);
                        }
                    }

                    doctor.setHospitals(hospitalSet);
                    for (Hospitals h : hospitalSet) {
                        h.getDoctors().add(doctor); 
                    }

                    session.save(doctor);
                    tx.commit();
                    session.close();

                    System.out.println("Doctor added successfully!");
                    break;
                }

                case 2: {
                    Session session = factory.openSession();
                    System.out.print("Enter Hospital ID to view its doctors: ");
                    int hospitalId = sc.nextInt();

                    Hospitals hospital = session.get(Hospitals.class, hospitalId);
                    if (hospital != null) {
                        System.out.println("Hospital: " + hospital.getHospital_name() + " (" + hospital.getHospital_location() + ")");
                        Set<Doctors> doctors = hospital.getDoctors();
                        if (doctors.isEmpty()) {
                            System.out.println("No doctors assigned to this hospital.");
                        } else {
                            System.out.println("Doctors:");
                            for (Doctors d : doctors) {
                                System.out.println(d.getDoctor_id() + ". " + d.getDoctor_name() + " [" + d.getSpecailization() + "]");
                            }
                        }
                    } else {
                        System.out.println("Hospital not found.");
                    }
                    session.close();
                    break;
                }

                case 3: {
                    Session session = factory.openSession();
                    System.out.print("Enter Doctor ID to view associated hospitals: ");
                    int doctorId = sc.nextInt();

                    Doctors doctor = session.get(Doctors.class, doctorId);
                    if (doctor != null) {
                        System.out.println("Doctor: " + doctor.getDoctor_name() + " [" + doctor.getSpecailization() + "]");
                        Set<Hospitals> hospitals = doctor.getHospitals();
                        if (hospitals.isEmpty()) {
                            System.out.println("This doctor is not assigned to any hospitals.");
                        } else {
                            System.out.println("Hospitals:");
                            for (Hospitals h : hospitals) {
                                System.out.println(h.getHospital_id() + ". " + h.getHospital_name() + " (" + h.getHospital_location() + ")");
                            }
                        }
                    } else {
                        System.out.println("Doctor not found.");
                    }
                    session.close();
                    break;
                }

                case 4:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid input! Please enter a number between 1 and 4.");
            }
        }

        factory.close();
        sc.close();
        System.out.println("Application closed.");
    }
}
