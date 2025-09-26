package com.sonya.spd.controller;

import com.sonya.spd.dto.PelanggaranDto;
import com.sonya.spd.dto.UserDto;
import com.sonya.spd.entity.User;
import com.sonya.spd.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/user/")
public class NotificationController {
    @Autowired
    private UserService userService;

    @Autowired
    private UserController userController;

    @GetMapping("/notifikasi/{nim}")
    public String notif(ModelMap model, @PathVariable String nim){
        model.put("user", userService.findUserByNim(nim));
        List<PelanggaranDto> poin = userService.getPoin(nim);
        int banyak = poin.size();
        model.addAttribute("banyak",banyak);
        model.addAttribute("poins",poin);
        return "mahasiswa/notifikasi";
    }
}
