package com.vaishnav.todoapp.service;

import com.vaishnav.todoapp.models.Task;
import com.vaishnav.todoapp.repository.MyRepoImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MyService {
    @Autowired
    private MyRepoImpl tasksRepo;

    public List<Task> getAllTasks() {
        return tasksRepo.findAll();
    }

    public void createTask(String title, String description) {
        Task task = new Task();
        task.setTitle(title);
        task.setDescription(description);
        task.setCompleted(false);

        tasksRepo.save(task);
    }

    public void deleteTask(Long id) {
        tasksRepo.deleteById(id);
    }

    public void toggleTask(Long id) {
        Optional<Task> taskOpt = tasksRepo.findById(id);
        if(taskOpt.isPresent()){
            Task task = taskOpt.get();
            task.setCompleted(!task.isCompleted());
            tasksRepo.save(task);
        }
        else{
            throw new IllegalArgumentException("Invalid Id Found!!");
        }
    }
}
