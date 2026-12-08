package be.ifapme.todo;

import java.sql.SQLException;
import java.util.List;

import be.ifapme.todo.task.console.ListTasksMenuEntry;
import be.ifapme.todo.task.console.MenuEntry;
import be.ifapme.todo.task.console.Terminal;
import be.ifapme.todo.task.console.TodoMenu;
import be.ifapme.todo.task.repositories.InMemoryTaskRepository;
import be.ifapme.todo.task.repositories.TaskRepository;

public class Main {
    public static void main(String[] args) throws SQLException {
        // Connection connection = new DatabaseConnection().todo();

        TaskRepository taskRepository = new InMemoryTaskRepository();
        Terminal terminal = new Terminal();
        ListTasksMenuEntry todoListEntry = new ListTasksMenuEntry(taskRepository, terminal);
        List<MenuEntry> todoEntries = List.of(todoListEntry);
        TodoMenu todoMenu = new TodoMenu(terminal, todoEntries);

        todoMenu.run();

        // taskRepository.add("test 1");
        // int id = taskRepository.add("test 2");
        // taskRepository.add("test 3");
        // IO.println("id ajouté: " + id);
        // Task task = taskRepository.findOne(id);
        // IO.println(task);
        // taskRepository.rename(id, "test modified");
        // IO.println(task);
        // taskRepository.markAsDone(id);
        // IO.println(task);
        // IO.println(taskRepository.findAll().size());
        // taskRepository.delete(id);
        // IO.println(taskRepository.findAll().size());
    }
}
