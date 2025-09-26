package com.sonya.spd.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;
import java.util.List;

@Controller
@RequestMapping("/staff/")
public class PeraturanController {
    @GetMapping("/peraturan")
    public String peraturan(){
        return "spd/peraturan";
    }

}
