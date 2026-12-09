package com.example.eic_appeal.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class MainController {

    @GetMapping("/")
    public String showMain() {
        return "dashboard";
    }

    @GetMapping("/cases")
    public String showCases() {
        return "cases";
    }

    @GetMapping("/appeals")
    public String showAppeals() {
        return "appeals";
    }
}
