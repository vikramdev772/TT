package com.example.myapp.controller;

import com.example.myapp.model.User;
import com.example.myapp.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {

    @Autowired
    UserRepository userRepository;

    @GetMapping("/register")
    String m1() {
        return "signup";
    }

     @PostMapping("/api/signup")
    String m2(
            @RequestParam("n") String n,
            @RequestParam("e") String e,
            @RequestParam("p") String p,
            Model m) {
        System.out.println("Name : " + n);
        System.out.println("Email : " + e);
        System.out.println("Pass : " + p);

        User user = new User(n, e, p);
        userRepository.save(user);

        m.addAttribute("x", n);
        m.addAttribute("y", e);
        m.addAttribute("z", p);

        return "admin";
    }

    @GetMapping("/admin")
    String m3() {
        return "admin";
    }

}
