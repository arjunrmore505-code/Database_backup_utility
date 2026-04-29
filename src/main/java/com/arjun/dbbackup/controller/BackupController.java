package com.arjun.dbbackup.controller;

import com.arjun.dbbackup.model.Student;
import com.arjun.dbbackup.repository.StudentRepository;
import com.arjun.dbbackup.repository.StudentPgRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.FileWriter;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;
import java.io.BufferedReader;
import java.io.InputStreamReader;

@RestController
@RequestMapping("/backup")
@CrossOrigin
public class BackupController {

    @Autowired
    private StudentRepository mysqlRepo;

    @Autowired
    private StudentPgRepository pgRepo;

    // ✅ DOWNLOAD BACKUP (MySQL + PostgreSQL)
    @GetMapping("/download/{email}")
    public String downloadBackup(@PathVariable String email,
                                 @RequestParam(defaultValue = "mysql") String db) {

        try {

            List<Student> students;

            // 🔥 choose DB
            if(db.equals("pg")){
                students = pgRepo.findByEmail(email);
            } else {
                students = mysqlRepo.findByEmail(email);
            }

            if(students.isEmpty()){
                return "No data found";
            }

            // 🔥 safe filename
            String studentName = students.get(0).getName();
            if(studentName == null || studentName.trim().isEmpty()){
                studentName = "student";
            }
            studentName = studentName.replaceAll("\\s+", "_");

            // 🔥 ensure folder exists
            File folder = new File("downloads");
            if(!folder.exists()){
                folder.mkdir();
            }

            String path = "downloads/" + studentName + "_" + email + ".csv";

            FileWriter writer = new FileWriter(path, false);

            writer.append("Email,Name,RegistrationNo,Branch,Subject,Marks\n");

            for(Student s : students){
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

            return "Backup Updated Successfully";

        } catch (Exception e){
            e.printStackTrace();
            return "Error creating backup";
        }
    }

    // ✅ RESTORE BACKUP (default → MySQL)
    @PostMapping("/restore")
    public String restoreBackup(@RequestParam("file") MultipartFile file,
                                @RequestParam(defaultValue = "mysql") String db){

        try{

            BufferedReader reader =
                    new BufferedReader(new InputStreamReader(file.getInputStream()));

            String line;

            // skip header
            reader.readLine();

            while((line = reader.readLine()) != null){

                String[] data = line.split(",");

                Student s = new Student();

                s.setEmail(data[0]);
                s.setName(data[1]);
                s.setRegistrationNo(data[2]);
                s.setBranch(data[3]);
                s.setSubject(data[4]);
                s.setMarks(Integer.parseInt(data[5]));

                // 🔥 choose DB
                if(db.equals("pg")){
                    pgRepo.save(s);
                } else {
                    mysqlRepo.save(s);
                }
            }

            return "Database restored successfully";

        }
        catch(Exception e){
            e.printStackTrace();
            return "Restore failed";
        }
    }

}