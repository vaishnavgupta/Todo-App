package com.vaishnav.todoapp.repository;

import com.vaishnav.todoapp.models.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MyRepoImpl extends JpaRepository<Task,Long> {

}
