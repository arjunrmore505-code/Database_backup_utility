package com.arjun.dbbackup.repository;

import com.arjun.dbbackup.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentPgRepository extends JpaRepository<Student, Long> {
    List<Student> findByEmail(String email);

    Student findByEmailAndSubject(String email, String subject);
}