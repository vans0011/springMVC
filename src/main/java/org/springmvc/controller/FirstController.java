package org.springmvc.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springmvc.model.User;
import org.springmvc.service.UserService;

@Controller
public class FirstController {
    @Autowired
    public UserService userService;

    @RequestMapping(value ="/", method = RequestMethod.GET)
    public String getTest(Model model){
        model.addAttribute("User", userService.getUsers());
        return "just";
    }

    @RequestMapping("/delete/{id}")
    public String deleteUSer(@PathVariable int id){
        userService.deleteUser(id);
        return "redirect:/";
    }

    @RequestMapping("/save")
    public String saveUser(@RequestParam("name") String name,
                            @RequestParam("lastName") String lastName,
                            @RequestParam("age") int age){
        userService.createUser(new User(name,age,lastName));
        return "redirect:/";
    }

    @RequestMapping("/updateForm/{id}")
    public String updateUser(@PathVariable("id") int id,Model model){
        model.addAttribute("user", userService.readUser(id));
        return "updateForm";

    }

    @RequestMapping("/update")
    public String updateForm(@RequestParam("id") int id,
                             @RequestParam("name") String name,
                             @RequestParam("lastName") String lastName,
                             @RequestParam("age") int age){
        User temp = new User(name,age,lastName);
        temp.setId(id);

        userService.updateUser(temp);


        return "redirect:/";
    }

}
