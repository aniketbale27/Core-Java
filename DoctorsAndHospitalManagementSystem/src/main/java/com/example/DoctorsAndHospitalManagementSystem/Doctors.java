package com.example.DoctorsAndHospitalManagementSystem;

import java.util.Set;

import javax.persistence.*;

@Entity
public class Doctors {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int doctor_id;

    private String doctor_name;

    private String specailization;

    @ManyToMany
    @JoinTable(
        name = "doctor_hospital",
        joinColumns = @JoinColumn(name = "doctor_id"), 
        inverseJoinColumns = @JoinColumn(name = "hospital_id") 
    )
    private Set<Hospitals> hospitals;

    public int getDoctor_id() {
        return doctor_id;
    }

    public void setDoctor_id(int doctor_id) {
        this.doctor_id = doctor_id;
    }

    public String getDoctor_name() {
        return doctor_name;
    }

    public void setDoctor_name(String doctor_name) {
        this.doctor_name = doctor_name;
    }

    public String getSpecailization() {
        return specailization;
    }

    public void setSpecailization(String specailization) {
        this.specailization = specailization;
    }

    public Set<Hospitals> getHospitals() {
        return hospitals;
    }

    public void setHospitals(Set<Hospitals> hospitals) {
        this.hospitals = hospitals;
    }

    @Override
    public String toString() {
        return "Doctors [doctor_id=" + doctor_id + ", doctor_name=" + doctor_name + ", specailization=" + specailization + "]";
    }
}
