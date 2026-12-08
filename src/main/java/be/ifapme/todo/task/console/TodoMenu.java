package be.ifapme.todo.task.console;

import java.util.List;

public class TodoMenu {
    private Terminal terminal;
    private List<MenuEntry> entries;

    public TodoMenu(Terminal terminal, List<MenuEntry> entries) {
        if (terminal == null) {
            throw new IllegalArgumentException("Terminal cannot be null.");
        }

        if (entries == null || entries.isEmpty()) {
            throw new IllegalArgumentException("Entries cannot be empty.");
        }

        this.terminal = terminal;
        this.entries = entries;
    }

    public void run() {
        this.showMenu();
        Integer choice = this.terminal.askNumber("Choix: ", "Choix invalide");

        if (choice == 0) {
            this.terminal.show("À bientôt !");
            return;
        }

        // 1. Lister les tâches => i = 0
        // 2. Ajouter une tâche => i = 1
        // 3. Marquer une tâche comme faite => i = 2
        // 4. Renommer une tâche => i = 3
        // 5. Supprimer une tâche => i = 4
        // Size = 5
        // 6 > 5 => invalide
        if (choice == null || choice > this.entries.size()) {
            this.terminal.show("Choix invalide");
        } else {
            MenuEntry entry = this.entries.get(choice - 1);
            entry.run();
        }

        this.run();
    }

    public void showMenu() {
        this.terminal.show("");
        this.terminal.show("=== Ma to-do list ===");
        for (int i = 0; i < entries.size(); i++) {
            this.terminal.show((i + 1) + ". " + this.entries.get(i).getLabel());
        }

        this.terminal.show("0. Quitter");
    }
}
