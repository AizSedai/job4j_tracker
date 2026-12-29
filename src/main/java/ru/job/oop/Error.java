package ru.job.oop;

public class Error {
    private boolean active;
    private int status;
    private String message;

    public Error() {

    }

    public Error(boolean active, int status, String message) {
        this.active = active;
        this.status = status;
        this.message = message;
    }

    public void show() {
        System.out.println("Active:" + active);
        System.out.println("Status:" + status);
        System.out.println("Message:" + message);
    }

    public static void main(String[] args) {
        Error error = new Error();
        Error error1 = new Error(true, 404, "Сервер не найден");
        error.show();
        error1.show();
    }
}
