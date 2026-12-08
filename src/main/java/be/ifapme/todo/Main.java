package be.ifapme.todo;

import java.sql.Connection;
import java.sql.SQLException;

import be.ifapme.todo.database.DatabaseConnection;
import be.ifapme.todo.task.models.Task;
import be.ifapme.todo.task.repositories.InMemoryTaskRepository;
import be.ifapme.todo.task.repositories.TaskRepository;

public class Main {
    public static void main(String[] args) throws SQLException {
        Connection connection = new DatabaseConnection().todo();

        TaskRepository taskRepository = new InMemoryTaskRepository();
        taskRepository.add("test 1");
        int id = taskRepository.add("test 2");
        taskRepository.add("test 3");
        IO.println("id ajouté: " + id);
        Task task = taskRepository.findOne(id);
        IO.println(task);
        taskRepository.rename(id, "test modified");
        IO.println(task);
        taskRepository.markAsDone(id);
        IO.println(task);
        IO.println(taskRepository.findAll().size());
        taskRepository.delete(id);
        IO.println(taskRepository.findAll().size());
    }
}
