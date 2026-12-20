package com.example.student.StudentContrlloer;


import com.example.student.Api.ApiResponse;
import com.example.student.Model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/student")
public class StudentController {
    ArrayList<Student> students = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Student> getStudent() {
        return students;
    }

    @PostMapping("/add")
    public ApiResponse addStudent(@RequestBody Student student) {
        students.add(student);
        return new ApiResponse("The Student add successfully.");
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateStudent(@PathVariable int index, @RequestBody Student student) {
        students.set(index, student);
        return new ApiResponse("The Student updated successfully.");

    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteStudent(@PathVariable int index) {
        students.remove(index);
        return new ApiResponse("The student deleted successfully.");

    }

    @GetMapping("/honors")
    public ArrayList<String> getHonors() {
        ArrayList<String> honors = new ArrayList<>();
        for (Student student : students) {
            if (student.getGPA() >= 4.50)
                honors.add(student.getName() + " First honor");

            else if (student.getGPA() >= 4.00) {
                honors.add(student.getName() + " Second honor");
            }
        }
        return honors;
    }


    @GetMapping("/avre")
    public ArrayList<Student> avre() {

        ArrayList<Student> avre = new ArrayList<>();

        double sum = 0;

        for (Student student : students) {
            sum += student.getGPA();
        }

        double aver = sum / students.size();

        for (Student student : students) {
            if (student.getGPA() > aver) {
                avre.add(student);
            }
        }

        return avre;

    }
}
