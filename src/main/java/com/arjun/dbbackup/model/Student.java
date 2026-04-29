package com.arjun.dbbackup.model;

import jakarta.persistence.*;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;
    private String name;
    private String registrationNo;
    private String branch;
    private String subject;
    private int marks;

    public Student(){}

    public Long getId(){ return id; }

    public String getEmail(){ return email; }
    public void setEmail(String email){ this.email=email; }

    public String getName(){ return name; }
    public void setName(String name){ this.name=name; }

    public String getRegistrationNo(){ return registrationNo; }
    public void setRegistrationNo(String registrationNo){ this.registrationNo=registrationNo; }

    public String getBranch(){ return branch; }
    public void setBranch(String branch){ this.branch=branch; }

    public String getSubject(){ return subject; }
    public void setSubject(String subject){ this.subject=subject; }

    public int getMarks(){ return marks; }
    public void setMarks(int marks){ this.marks=marks; }
}
