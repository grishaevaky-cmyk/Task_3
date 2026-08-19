package ru.praktikum.stellarburgers.api;

/**
 * Данные для авторизации пользователя через API.
 */
public class UserCredentials {

    private final String email;
    private final String password;

    private UserCredentials(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public static UserCredentials from(User user) {
        return new UserCredentials(user.getEmail(), user.getPassword());
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}
