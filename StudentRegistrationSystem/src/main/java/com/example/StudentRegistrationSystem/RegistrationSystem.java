package com.example.StudentRegistrationSystem;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "Student_Data")
public class RegistrationSystem {

    @Id
    @Column(name = "Student_id")
    private int id;

    @Column(name = "Student_Name")
    private String name;
    
    @Column(name = "Student_Email")
    private String email;

    @Column(name = "Student_Course")
    private String course;
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    // toString() method
    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", email=" + email + ",course = " + course +" ]";
    }
}
