package web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import web.model.Role;
import web.model.User;
import web.service.UserServiceImpl;

import java.util.List;

@Controller
@RequestMapping("/users")
@Component
public class UserController {
    private UserServiceImpl userService;
    @Autowired
    public UserController(UserServiceImpl userService) {
        this.userService = userService;
    }

    @GetMapping
    public String getAllUsers(@RequestParam(value = "id", required = false) Integer id, Model model) {
        model.addAttribute("roles", Role.values());
        if (id == null) {
            List<User> users = userService.getAll();
            model.addAttribute("users", users);
            return "users";
        } else {
            User user = userService.getUserById(id);
            model.addAttribute("user", user);
            model.addAttribute("isNew", false);
            return "user";
        }
    }
    @GetMapping("/create")
    public String getUserById(Model model) {
        model.addAttribute("roles", Role.values());
        model.addAttribute("isNew", true);
        return "user";
    }

    @PostMapping("/create")
    public String add(@ModelAttribute User user) {
        userService.add(user);
        return "redirect:/users?id=" + user.getId();
    }
    @PostMapping("/update")
    public String update(@RequestParam Integer id, @ModelAttribute User user) {
        userService.update(user);
        return "redirect:/users?id=" + user.getId();
    }
    @PostMapping("/delete")
    public String delete(@RequestParam Integer id, @ModelAttribute User user) {
        userService.delete(user);
        return "redirect:/users";
    }
}
