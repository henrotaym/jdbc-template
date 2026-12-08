package be.ifapme.todo.task.repositories;

import java.util.List;

import be.ifapme.todo.task.models.Task;

public interface TaskRepository {
    List<Task> findAll();

    Task findOne(int id);

    int add(String name);

    boolean markAsDone(int id);

    boolean rename(int id, String name);

    boolean delete(int id);
}
