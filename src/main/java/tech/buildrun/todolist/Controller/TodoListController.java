package tech.buildrun.todolist.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tech.buildrun.todolist.Controller.Dto.TaskDescription;
import tech.buildrun.todolist.Domain.Task;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/tasks")
public class TodoListController {

    private List<Task> tasks = new ArrayList<>();

    // Consulta de tarefas

    @GetMapping
    public ResponseEntity<List<Task>> listTasks(){
        return ResponseEntity.ok(tasks);
    }


    // Inclusão de tarefas

    @PostMapping

    public void createTask(@RequestBody Task task){

        tasks.add(task);
    }


    // Remoção de tarefas

    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(@PathVariable long taskId){
        tasks.removeIf(task -> task.id().equals(taskId));

        return ResponseEntity.noContent().build();
    }


    @PutMapping("{taskId}")
    public ResponseEntity<Void> updateTask(@PathVariable long taskId, @RequestBody TaskDescription dto){

        tasks.stream().map(task -> {
            if (task.id().equals(taskId)){
                return new Task(task.id(), dto.description());
            }
            return task;
        }).collect(Collectors.toCollection(ArrayList::new));

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> clearTasks(){
        tasks = new ArrayList<>();
        return ResponseEntity.noContent().build();
    }












}
