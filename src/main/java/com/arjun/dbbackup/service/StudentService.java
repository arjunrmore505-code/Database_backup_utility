package com.arjun.dbbackup.service;

import com.arjun.dbbackup.model.Student;
import com.arjun.dbbackup.repository.StudentRepository;
import com.arjun.dbbackup.repository.StudentPgRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository mysqlRepository;
    private final StudentPgRepository pgRepository;

    public StudentService(StudentRepository mysqlRepository,
                          StudentPgRepository pgRepository){
        this.mysqlRepository = mysqlRepository;
        this.pgRepository = pgRepository;
    }

    // 🔥 SAVE (MySQL + PostgreSQL)
    public Student save(Student student, String db){

        if(db.equals("pg")){

            // PostgreSQL logic
            Student existing = pgRepository
                    .findByEmailAndSubject(student.getEmail(), student.getSubject());

            if(existing != null){

                existing.setMarks(student.getMarks());
                existing.setName(student.getName());
                existing.setRegistrationNo(student.getRegistrationNo());
                existing.setBranch(student.getBranch());

                return pgRepository.save(existing);

            } else {
                return pgRepository.save(student);
            }

        } else {

            // MySQL logic
            Student existing = mysqlRepository
                    .findByEmailAndSubject(student.getEmail(), student.getSubject());

            if(existing != null){

                existing.setMarks(student.getMarks());
                existing.setName(student.getName());
                existing.setRegistrationNo(student.getRegistrationNo());
                existing.setBranch(student.getBranch());

                return mysqlRepository.save(existing);

            } else {
                return mysqlRepository.save(student);
            }
        }
    }

    // 🔥 GET DATA (MySQL + PostgreSQL)
    public List<Student> getByEmail(String email, String db){

        if(db.equals("pg")){
            return pgRepository.findByEmail(email);
        } else {
            return mysqlRepository.findByEmail(email);
        }
    }
}