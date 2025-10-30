package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import com.example.demo.model.User;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/users")
public class UserController {

    private List<User> users = new ArrayList<User>();

    @PostMapping
    public String addUser(@RequestBody User user){
        users.add(user);
        return "User added successfully: " + user.getName();
    }

    @GetMapping
    public List<User> getUsers(){
        return users;
    }

    @PutMapping("/{name}")
    public String updateUser(@PathVariable String name, @RequestBody User updatedUser){
        for(User user : users){
            if(user.getName().equalsIgnoreCase(name)){
                user.setAge(updatedUser.getAge());
                user.setCity(updatedUser.getCity());
                return "User updated successfully: " + name;
            }
        }
        return "User not found";
    }
}
