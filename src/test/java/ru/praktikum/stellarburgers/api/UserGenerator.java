package ru.praktikum.stellarburgers.api;

import java.util.UUID;

/**
 * Генерирует уникальные тестовые данные пользователей.
 */
public final class UserGenerator {

    private static final int MINIMUM_PASSWORD_LENGTH = 6;
    private static final String SHORT_PASSWORD = "12345";

    private UserGenerator() {
    }

    public static User randomUser() {
        String uniqueSuffix = uniqueSuffix();
        return new User(
                "stellar-tester-" + uniqueSuffix + "@yandex.ru",
                "password" + uniqueSuffix,
                "Тестер" + uniqueSuffix);
    }

    /**
     * Пользователь с паролем короче минимально допустимых {@value #MINIMUM_PASSWORD_LENGTH} символов.
     */
    public static User userWithShortPassword() {
        String uniqueSuffix = uniqueSuffix();
        return new User(
                "stellar-tester-" + uniqueSuffix + "@yandex.ru",
                SHORT_PASSWORD,
                "Тестер" + uniqueSuffix);
    }

    private static String uniqueSuffix() {
        return UUID.randomUUID().toString().substring(0, 8);
    }
}
