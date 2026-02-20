package com.example.spring_mvc_lab.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller
public class AboutController {
    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("textHello", "Hello Aril from about page");

        model.addAttribute("tempatTanggalLahir", "sosor balna, 13 april 2006");
        model.addAttribute("alamat", "sumbul, Indonesia");
        model.addAttribute("email", "arilsgl@gmail.com");
        model.addAttribute("noTelepon", "081396155086");
        model.addAttribute("pendidikan", "SMA");
        model.addAttribute("hobi", "Swimming");
        return "about";
    }
}