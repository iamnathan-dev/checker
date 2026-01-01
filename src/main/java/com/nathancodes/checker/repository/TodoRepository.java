package com.nathancodes.checker.repository;

import com.nathancodes.checker.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, Long> {
}