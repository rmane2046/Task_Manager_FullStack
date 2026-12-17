package com.rohan.taskmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rohan.taskmanager.model.Task;

public interface TaskRepository extends JpaRepository<Task, Integer> {
}
