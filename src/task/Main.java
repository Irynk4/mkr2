package task;

public class Main {
    public static void main(String[] args) {
        EventManager manager = EventManager.getInstance();

        LogModule logger = new LogModule();
        UserInterface ui = new UserInterface();
        AuthModule auth = new AuthModule();

        manager.subscribe("LOGIN", logger);
        manager.subscribe("LOGOUT", logger);
        manager.subscribe("ACCESS_ERROR", logger);

        manager.subscribe("LOGIN", ui);
        manager.subscribe("ACCESS_ERROR", ui);

        auth.loginUser("Iryna");
        auth.triggerAccessError("Спроба доступу до /admin без прав");
        auth.logoutUser("Iryna");
    }
}