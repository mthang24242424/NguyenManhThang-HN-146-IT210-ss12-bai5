package com.example.bai5.controller;

import com.example.bai5.model.Doctor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class DoctorController {

    private List<Doctor> doctors = new ArrayList<>();

    // Hiển thị danh sách
    @GetMapping("/doctors")
    public String listDoctors(Model model) {
        model.addAttribute("list", doctors);
        return "list";
    }

    // Form thêm
    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "form";
    }

    // Lưu bác sĩ
    @PostMapping("/save")
    public String saveDoctor(@ModelAttribute Doctor doctor) {
        doctors.add(doctor);
        return "redirect:/doctors";
    }

    // Tìm kiếm theo phone
    @GetMapping("/search")
    public String search(@RequestParam String phone, Model model) {
        List<Doctor> result = new ArrayList<>();

        for (Doctor d : doctors) {
            if (d.getPhone().equals(phone)) {
                result.add(d);
            }
        }

        model.addAttribute("list", result);
        return "list";
    }
}
