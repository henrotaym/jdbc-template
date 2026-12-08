package be.ifapme.todo.task.models;

import be.ifapme.todo.task.exceptions.InvalidTaskNameException;

public class Task {
    private int id;
    private String name;
    private boolean done;

    private static final int MAX_NAME_LENGTH = 100;

    public Task(int id, String name, boolean done) {
        if (name == null || name.isBlank() || name.length() > MAX_NAME_LENGTH) {
            throw new InvalidTaskNameException(MAX_NAME_LENGTH);
        }

        if (id <= 0) {
            throw new IllegalArgumentException("Id cannot be less than 1.");
        }

        this.id = id;
        this.name = name;
        this.done = done;
    }

    public String getName() {
        return this.name;
    }

    public boolean isDone() {
        return this.done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return this.id;
    }

    @Override
    public String toString() {
        return (this.done ? "[x]" : "[ ]") + " " + this.id + ". " + this.name;
    }
}
