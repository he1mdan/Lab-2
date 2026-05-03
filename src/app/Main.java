package app;

// 1. Сутність (застосовано "Інкапсуляція поля")
class User {
    private String username;
    private String email;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}

// 2. Клас з бізнес-логікою (застосовано "Виділення методу")
class UserService {

    public User registerUser(String username, String email) {
        validateUserData(username, email);
        return createAndSaveUser(username, email);
    }

    private void validateUserData(String username, String email) {
        if (username == null || username.length() < 3) {
            throw new IllegalArgumentException("Невалидное имя пользователя");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Невалидный email");
        }
    }

    private User createAndSaveUser(String username, String email) {
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);

        System.out.println("Пользователь " + user.getUsername() + " успешно сохранен!");
        return user;
    }
}

// 3. Головний клас для перевірки працездатності
public class Main {
    public static void main(String[] args) {
        UserService service = new UserService();
        service.registerUser("Max", "max@example.com");
    }
}