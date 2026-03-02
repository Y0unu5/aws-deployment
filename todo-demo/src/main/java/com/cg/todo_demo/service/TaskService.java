package com.cg.todo_demo.service;

import com.cg.todo_demo.entity.Task;
import com.cg.todo_demo.repo.TaskRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepo taskRepo;
    private final Logger log= LoggerFactory.getLogger(TaskService.class);

    public TaskService(TaskRepo taskRepo) {
        this.taskRepo = taskRepo;
    }
    public List<Task> getAllTasks(){
        return taskRepo.findAll();
    }
    public  Task addTask(Task task){
        log.info("Task published {}", task.getTaskName(),task.getDescription());
        return taskRepo.save(task);
    }

    public void deleteTask(Long id){
        taskRepo.deleteById(id);
    }
}
