package com.duva.todo.repository;

import com.duva.todo.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


/**
  Repository interface for Task entity.
  Extends JpaRepository to provide CRUD operations
  and database access methods for Task without
  requiring manual implementation.
 */
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

}
