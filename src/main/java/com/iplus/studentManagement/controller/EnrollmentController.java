package com.iplus.studentManagement.controller;

import com.iplus.studentManagement.entity.Course;
import com.iplus.studentManagement.entity.Enrollment;
import com.iplus.studentManagement.entity.Student;
import com.iplus.studentManagement.service.CourseService;
import com.iplus.studentManagement.service.EnrollmentService;
import com.iplus.studentManagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;
    @Autowired
    private StudentService studentService;
    @Autowired
    private CourseService courseService;

    @GetMapping
    public String listEnrollments(Model model) {
        model.addAttribute("enrollments", enrollmentService.findAll());
        return "enrollments";
    }

    @GetMapping("/new")
    public String createEnrollmentForm(Model model) {
        model.addAttribute("enrollment", new Enrollment());
        model.addAttribute("students", studentService.findAll());
        model.addAttribute("courses", courseService.findAll());
        return "create_enrollment";
    }

    @GetMapping("/edit/{id}")
    public String editEnrollmentForm(@PathVariable Long id, Model model) {
        model.addAttribute("enrollment", enrollmentService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid enrollment Id:" + id)));
        model.addAttribute("students", studentService.findAll());
        model.addAttribute("courses", courseService.findAll());
        return "edit_enrollment";
    }

    @GetMapping("/delete/{id}")
    public String deleteEnrollment(@PathVariable Long id) {
        enrollmentService.deleteById(id);
        return "redirect:/enrollments";
    }

    // CORRECTED: This is the only saveEnrollment method
    @PostMapping
    public String saveEnrollment(@RequestParam("studentId") Long studentId,
                                 @RequestParam("courseId") Long courseId,
                                 @RequestParam("grade") String grade) {

        Student student = studentService.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid student Id:" + studentId));
        Course course = courseService.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid course Id:" + courseId));

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setGrade(grade);

        enrollmentService.save(enrollment);
        return "redirect:/enrollments";
    }

    // CORRECTED: This is the only updateEnrollment method
    @PostMapping("/update/{id}")
    public String updateEnrollment(@PathVariable Long id,
                                   @RequestParam("studentId") Long studentId,
                                   @RequestParam("courseId") Long courseId,
                                   @RequestParam("grade") String grade) {
        
        Enrollment enrollment = enrollmentService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid enrollment Id:" + id));

        Student student = studentService.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid student Id:" + studentId));
        Course course = courseService.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid course Id:" + courseId));

        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setGrade(grade);

        enrollmentService.save(enrollment);
        return "redirect:/enrollments";
    }

    @GetMapping("/student/{studentId}")
    public String getEnrollmentsForStudent(@PathVariable Long studentId, Model model) {
        Student student = studentService.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid student Id:" + studentId));
        
        // This is a more efficient way to get enrollments for a student
        List<Enrollment> enrollments = enrollmentService.findAll()
                .stream()
                .filter(e -> e.getStudent() != null && e.getStudent().getId().equals(studentId))
                .collect(Collectors.toList());

        model.addAttribute("student", student);
        model.addAttribute("enrollments", enrollments);
        
        return "student_enrollments"; 
    }
}