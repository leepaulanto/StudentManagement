package com.iplus.studentManagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.iplus.studentManagement.service.StudentService;

public class GradingController {
    @Autowired
    private StudentService studentService;

    @GetMapping("/grades")
    public String showGradingPage(Model model) {
        // Fetch all students and add them to the model
        // so they can be shown in the dropdown on grades.html
        model.addAttribute("students", studentService.findAll());
        return "grades"; // This will display the grades.html template
    }
}
