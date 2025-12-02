package task;

public class UserInterface implements EventListener {
    @Override
    public void update(String eventType, String message) {
        if (eventType.equals("LOGIN")) {
            System.out.println("[task.UserInterface]: Ласкаво просимо! (" + message + ")");
        } else if (eventType.equals("ACCESS_ERROR")) {
            System.out.println("[task.UserInterface]: Увага! " + message);
        }
    }
}