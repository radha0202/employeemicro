package com.example.employeemicroservice.controller;

import com.example.employeemicroservice.model.Employee;
import org.springframework.web.bind.annotation.*;

import java.io.FileWriter;
import java.io.IOException;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private static final String FILE_PATH = "employees.txt";

    @PostMapping("/add")
    public String addEmployee(@RequestBody Employee employee) {
        try (FileWriter writer = new FileWriter(FILE_PATH, true)) {
            writer.write(employee.toString() + "\n");
        } catch (IOException e) {
            e.printStackTrace();
            return "Error saving employee details";
        }
        return "Employee saved successfully!";
    }
}
