package be.ifapme.todo.task.console;

public class Terminal {
    public void show(Object message) {
        IO.println(message);
    }

    public String ask(String question) {
        return IO.readln(question);
    }

    public Integer askNumber(String question, String errorMessage) {
        String number = this.ask(question);

        try {
            return Integer.parseInt(number);
        } catch (NumberFormatException exception) {
            this.show(errorMessage);
            return null;
        }
    }

    public Integer askId() {
        return this.askNumber("ID: ", "ID invalide");
    }
}
