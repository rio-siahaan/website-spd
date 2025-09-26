package com.sonya.spd.controller;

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

@Controller
@SessionAttributes("nim")
public class LoginController {
    private String getLogedinNim() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();
        return authentication.getName();
    }

    @Autowired
    private UserService userService;

    @RequestMapping("/login")
    public String loginForm(ModelMap model) {
        String nim = getLogedinNim();

        model.put("nim", nim);
        return "Login";
    }

//    @RequestMapping(value = "/login", method = RequestMethod.POST)
//    public String login(@Valid
//                            @ModelAttribute("user") UserDto userDto,
//                        BindingResult result,
//                        ModelMap model){
//
//            User nim = userService.findUserByNim(userDto.getNim());
//
//            if (nim == null) {
//                result.rejectValue(
//                        "nim",
//                        "error",
//                        "User not found."
//                );
//            }
//
//            if (result.hasErrors()) {
//                return "redirect:/loginPage";
//            }
//
//            model.put("nim", nim);
//            return "redirect:/";
//    }

    @GetMapping("/registration")
    public String registrationForm(Model model) {
        UserDto user = new UserDto();
        model.addAttribute("user", user);
        return "Register";
    }

    @PostMapping("/registration")
    public String registration(
            @Valid @ModelAttribute("user") UserDto userDto,
            BindingResult result,
            Model model) {
        User existingUser = userService.findUserByNim(userDto.getNim());

        if (existingUser != null)
            result.rejectValue("nim", null,
                    "User already registered !!!");

        if (result.hasErrors()) {
            model.addAttribute("user", userDto);
            return "redirect:/registration?error";
        }

        userService.saveUser(userDto);
        return "redirect:/registration?success";
    }
}
