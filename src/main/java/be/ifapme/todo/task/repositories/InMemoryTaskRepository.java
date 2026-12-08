package be.ifapme.todo.task.repositories;

import java.util.ArrayList;
import java.util.List;

import be.ifapme.todo.task.models.Task;

public class InMemoryTaskRepository implements TaskRepository {
    private List<Task> tasks = new ArrayList<>();

    public List<Task> findAll() {
        return this.tasks;
    }

    public boolean markAsDone(int id) {
        Task task = this.tasks.get(id - 1);
        if (task == null) {
            return false;
        }

        // optique mutable
        task.setDone(true);

        // optique immuable (l'objet récupéré de la db ne peut jamais changer)
        // Task newTask = new Task(id, task.getName(), true);
        // this.tasks.put(id, newTask);
        return true;
    }

    public boolean rename(int id, String name) {
        Task task = this.tasks.get(id - 1);
        if (task == null) {
            return false;
        }

        task.setName(name);
        return true;
    }

    public int add(String name) {
        // tableau de 3 élements
            // size => 3
            // accéder à l'id 2 => le second élement du tableau => index 1 => id - 1
            // ajouter élement => id 4 => size (3) + 1

        int id = this.tasks.size() + 1;
        Task task = new Task(id, name, false);
        this.tasks.add(task);

        return id;
    }

    public boolean delete(int id) {
        // Sur une suppression dans un arrayList, tous les éléments à droite se décalent => perte de l'id initialement donné
        // hashmap serait plus proche de la réalité
        // Accepté par souci de simplicité dans cette exemple
        this.tasks.remove(id - 1);

        return true;
    }

    public Task findOne(int id) {
        return this.tasks.get(id - 1);
    }
}
