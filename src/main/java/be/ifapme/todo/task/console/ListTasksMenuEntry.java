package be.ifapme.todo.task.console;

import java.util.List;

import be.ifapme.todo.task.models.Task;
import be.ifapme.todo.task.repositories.TaskRepository;

public class ListTasksMenuEntry implements MenuEntry {
    private TaskRepository taskRepository;
    private Terminal terminal;

    public ListTasksMenuEntry(TaskRepository taskRepository, Terminal terminal) {
        if (taskRepository == null) {
            throw new IllegalArgumentException("Task repository cannot be null");
        }

        if (terminal == null) {
            throw new IllegalArgumentException("Terminal cannot be null");
        }

        this.taskRepository = taskRepository;
        this.terminal = terminal;
    }

    public String getLabel() {
        return "Lister les tâches";
    }

    public void run() {
        List<Task> tasks = this.taskRepository.findAll();

        if (tasks.isEmpty()) {
            this.terminal.show("Aucune tâche.");
            return;
        }

        for (Task task : tasks) {
            this.terminal.show(task);
        }
    }
}
