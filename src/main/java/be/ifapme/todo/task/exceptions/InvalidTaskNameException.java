package be.ifapme.todo.task.exceptions;

public class InvalidTaskNameException extends RuntimeException {
    public InvalidTaskNameException(int maxLength) {
        super("Name must be between 1 and " + maxLength + " characters.");
    }
}
