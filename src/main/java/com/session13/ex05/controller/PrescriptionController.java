package com.session13.ex05.controller;

import com.session13.ex05.dao.PrescriptionDAO;
import com.session13.ex05.model.Prescription;
import com.session13.ex05.model.PrescriptionDetail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/prescriptions")
public class PrescriptionController {
    @Autowired
    private PrescriptionDAO dao;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("list", dao.findAll());
        return "list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("prescription", new Prescription());
        return "form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Prescription p, Model model) {
        for (PrescriptionDetail d : p.getDetails()) {
            if (d.getQuantity() < 0) {
                model.addAttribute("error", "Số lượng không được âm");
                return "form";
            }
        }

        dao.save(p);
        return "redirect:/prescriptions";
    }

    @GetMapping("/search")
    public String search(@RequestParam String code, Model model) {
        model.addAttribute("list", dao.findByPatientCode(code));
        return "list";
    }
}