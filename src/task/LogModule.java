package task;

public class LogModule implements EventListener {
    @Override
    public void update(String eventType, String message) {
        System.out.println("[task.LogModule]: Записано в лог подію '" + eventType + "': " + message);
    }
}