package com.arjun.dbbackup.service;

import com.arjun.dbbackup.model.Student;
import com.arjun.dbbackup.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AutoBackupService {

    @Autowired
    private StudentRepository repository;

    // ⏰ AUTO BACKUP EVERY 1 MINUTE (for testing)
    @Scheduled(fixedRate = 60000)
    public void autoBackup(){

        try{

            List<Student> allStudents = repository.findAll();

            if(allStudents.isEmpty()){
                return;
            }

            File folder = new File("downloads");
            if(!folder.exists()){
                folder.mkdir();
            }

            // 🔥 group by email
            Map<String, List<Student>> map = new HashMap<>();

            for(Student s : allStudents){
                map.computeIfAbsent(s.getEmail(), k -> new ArrayList<>()).add(s);
            }

            // 🔥 create ONE file per email
            for(String email : map.keySet()){

                List<Student> list = map.get(email);

                String studentName = list.get(0).getName();

                if(studentName == null || studentName.trim().isEmpty()){
                    studentName = "student";
                }
                studentName = studentName.replaceAll("\\s+", "_");

                String path = "downloads/" + studentName + "_" + email + ".csv";

                FileWriter writer = new FileWriter(path, false);

                writer.append("Email,Name,RegistrationNo,Branch,Subject,Marks\n");

                for(Student s : list){
                    writer.append(s.getEmail()).append(",")
                            .append(s.getName()).append(",")
                            .append(s.getRegistrationNo()).append(",")
                            .append(s.getBranch()).append(",")
                            .append(s.getSubject()).append(",")
                            .append(String.valueOf(s.getMarks()))
                            .append("\n");
                }

                writer.flush();
                writer.close();
            }

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}