package task;

public class AuthModule {
    private EventManager eventManager;

    public AuthModule() {
        this.eventManager = EventManager.getInstance();
    }

    public void loginUser(String username) {
        System.out.println("\n--- Користувач намагається увійти ---");
        eventManager.notify("LOGIN", "Користувач " + username + " успішно авторизувався.");
    }

    public void logoutUser(String username) {
        System.out.println("\n--- Користувач виходить ---");
        eventManager.notify("LOGOUT", "Користувач " + username + " вийшов із системи.");
    }

    public void triggerAccessError(String details) {
        System.out.println("\n--- Спроба несанкціонованого доступу ---");
        eventManager.notify("ACCESS_ERROR", "Помилка доступу: " + details);
    }
}