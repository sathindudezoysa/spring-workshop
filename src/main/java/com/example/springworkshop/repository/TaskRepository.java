package com.example.springworkshop.repository;

import com.example.springworkshop.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
