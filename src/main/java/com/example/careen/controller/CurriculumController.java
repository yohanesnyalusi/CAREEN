package com.example.careen.controller;

import com.example.careen.model.*;
import com.example.careen.repository.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CurriculumController {

    private final CollegeRepository collegeRepo;
    private final DepartmentRepository departmentRepo;
    private final ProgrammeRepository programmeRepo;
    private final CourseRepository courseRepo;

    public CurriculumController(CollegeRepository collegeRepo,
                                DepartmentRepository departmentRepo,
                                ProgrammeRepository programmeRepo,
                                CourseRepository courseRepo) {
        this.collegeRepo = collegeRepo;
        this.departmentRepo = departmentRepo;
        this.programmeRepo = programmeRepo;
        this.courseRepo = courseRepo;
    }

    // ------------------- COLLEGE -------------------
    @GetMapping("/colleges")
    public List<College> getColleges() {
        return collegeRepo.findAll();
    }

    @PostMapping("/colleges")
    public College createCollege(@RequestBody College college) {
        return collegeRepo.save(college);
    }

    @GetMapping("/colleges/{id}")
    public College getCollege(@PathVariable Long id) {
        return collegeRepo.findById(id).orElse(null);
    }

    @PutMapping("/colleges/{id}")
    public College updateCollege(@PathVariable Long id, @RequestBody College college) {
        return collegeRepo.findById(id)
                .map(existing -> {
                    existing.setName(college.getName());
                    existing.setLocation(college.getLocation());
                    return collegeRepo.save(existing);
                })
                .orElse(null);
    }

    @DeleteMapping("/colleges/{id}")
    public String deleteCollege(@PathVariable Long id) {
        collegeRepo.deleteById(id);
        return "College deleted with id " + id;
    }

    // ------------------- DEPARTMENT -------------------
    @GetMapping("/departments")
    public List<Department> getDepartments() {
        return departmentRepo.findAll();
    }

    @PostMapping("/departments")
    public Department createDepartment(@RequestBody Department department) {
        return departmentRepo.save(department);
    }

    @GetMapping("/departments/{id}")
    public Department getDepartment(@PathVariable Long id) {
        return departmentRepo.findById(id).orElse(null);
    }

    @PutMapping("/departments/{id}")
    public Department updateDepartment(@PathVariable Long id, @RequestBody Department department) {
        return departmentRepo.findById(id)
                .map(existing -> {
                    existing.setName(department.getName());
                    existing.setCollege(department.getCollege());
                    return departmentRepo.save(existing);
                })
                .orElse(null);
    }

    @DeleteMapping("/departments/{id}")
    public String deleteDepartment(@PathVariable Long id) {
        departmentRepo.deleteById(id);
        return "Department deleted with id " + id;
    }

    // ------------------- PROGRAMME -------------------
    @GetMapping("/programmes")
    public List<Programme> getProgrammes() {
        return programmeRepo.findAll();
    }

    @PostMapping("/programmes")
    public Programme createProgramme(@RequestBody Programme programme) {
        return programmeRepo.save(programme);
    }

    @GetMapping("/programmes/{id}")
    public Programme getProgramme(@PathVariable Long id) {
        return programmeRepo.findById(id).orElse(null);
    }

    @PutMapping("/programmes/{id}")
    public Programme updateProgramme(@PathVariable Long id, @RequestBody Programme programme) {
        return programmeRepo.findById(id)
                .map(existing -> {
                    existing.setTitle(programme.getTitle());
                    existing.setDuration(programme.getDuration());
                    existing.setDepartment(programme.getDepartment());
                    return programmeRepo.save(existing);
                })
                .orElse(null);
    }

    @DeleteMapping("/programmes/{id}")
    public String deleteProgramme(@PathVariable Long id) {
        programmeRepo.deleteById(id);
        return "Programme deleted with id " + id;
    }

    // ------------------- COURSE -------------------
    @GetMapping("/courses")
    public List<Course> getCourses() {
        return courseRepo.findAll();
    }

    @PostMapping("/courses")
    public Course createCourse(@RequestBody Course course) {
        return courseRepo.save(course);
    }

    @GetMapping("/courses/{id}")
    public Course getCourse(@PathVariable Long id) {
        return courseRepo.findById(id).orElse(null);
    }

    @PutMapping("/courses/{id}")
    public Course updateCourse(@PathVariable Long id, @RequestBody Course course) {
        return courseRepo.findById(id)
                .map(existing -> {
                    existing.setCode(course.getCode());
                    existing.setName(course.getName());
                    existing.setCredits(course.getCredits());
                    existing.setProgramme(course.getProgramme());
                    return courseRepo.save(existing);
                })
                .orElse(null);
    }

    @DeleteMapping("/courses/{id}")
    public String deleteCourse(@PathVariable Long id) {
        courseRepo.deleteById(id);
        return "Course deleted with id " + id;
    }
}
