package com.nathancodes.checker.repository;

import com.nathancodes.checker.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CheckerRepository extends JpaRepository<Todo, Long> {
}