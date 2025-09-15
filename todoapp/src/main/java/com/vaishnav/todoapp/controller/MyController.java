package com.vaishnav.todoapp.controller;

import com.vaishnav.todoapp.models.Task;
import com.vaishnav.todoapp.service.MyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class MyController {
    @Autowired
    private MyService myService;

    @GetMapping
    public String getTasks(Model model){
        List<Task> listOfTasks = myService.getAllTasks();
        model.addAttribute("taskList",listOfTasks);
        return "tasks";
    }

    @PostMapping
    public String createTask(@RequestParam String title, String description){
        myService.createTask(title,description);
        return "redirect:/";                            //Refreshes the tasks list
    }

    @GetMapping("/{id}/delete")
    public String deleteTask(@PathVariable Long id){
        myService.deleteTask(id);
        return "redirect:/";                            //Refreshes the tasks list
    }

    @GetMapping("/{id}/toggle")
    public String toggleTask(@PathVariable Long id){
        myService.toggleTask(id);
        return "redirect:/";                            //Refreshes the tasks list
    }

}
