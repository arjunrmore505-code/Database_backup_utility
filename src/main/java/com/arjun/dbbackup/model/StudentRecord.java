package com.arjun.dbbackup.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="student_records")
public class StudentRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;   // logged in gmail

    private String studentName;

    private String registrationNo;

    private String branch;

    private String subject;

    private int marks;
}
