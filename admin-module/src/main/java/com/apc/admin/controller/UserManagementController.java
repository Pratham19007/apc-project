package com.apc.admin.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import java.util.Arrays;
import java.util.List;

@Controller
public class UserManagementController {
    @GetMapping("/admin/users")
    public String users(Model model) {
        // Example static user list
        List<String> users = Arrays.asList("user1", "user2", "admin");
        model.addAttribute("users", users);
        return "admin-users";
    }
}
