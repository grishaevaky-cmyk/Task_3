package ru.praktikum.stellarburgers.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;

/**
 * Создаёт WebDriver для браузера, в котором запускается тест.
 * Яндекс.Браузер построен на Chromium, поэтому запускается через ChromeDriver с указанием
 * пути к yandexdriver и к исполняемому файлу браузера.
 */
public final class WebDriverFactory {

    public static final String CHROME = "chrome";
    public static final String YANDEX = "yandex";

    private static final String YANDEX_DRIVER_PATH_PROPERTY = "yandexdriver.path";
    private static final String YANDEX_BINARY_PATH_PROPERTY = "yandex.binary";

    private static final String WINDOW_SIZE_ARGUMENT = "--window-size=1920,1080";
    private static final String DISABLE_NOTIFICATIONS_ARGUMENT = "--disable-notifications";

    private WebDriverFactory() {
    }

    public static WebDriver create(String browserName) {
        switch (browserName) {
            case CHROME:
                return createChromeDriver();
            case YANDEX:
                return createYandexDriver();
            default:
                throw new IllegalArgumentException("Неизвестный браузер: " + browserName);
        }
    }

    private static WebDriver createChromeDriver() {
        return new ChromeDriver(commonOptions());
    }

    private static WebDriver createYandexDriver() {
        File yandexDriver = new File(yandexDriverPath());
        if (!yandexDriver.exists()) {
            throw new IllegalStateException(String.format(
                    "Не найден yandexdriver по пути «%s». Скачайте драйвер для своей версии Яндекс.Браузера "
                            + "(https://github.com/yandex/YandexDriver/releases) и положите его в папку drivers "
                            + "или укажите путь через -D%s=<путь>.",
                    yandexDriver.getAbsolutePath(), YANDEX_DRIVER_PATH_PROPERTY));
        }

        ChromeOptions options = commonOptions();
        options.setBinary(yandexBinaryPath());

        ChromeDriverService service = new ChromeDriverService.Builder()
                .usingDriverExecutable(yandexDriver)
                .usingAnyFreePort()
                .build();

        return new ChromeDriver(service, options);
    }

    private static ChromeOptions commonOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments(WINDOW_SIZE_ARGUMENT, DISABLE_NOTIFICATIONS_ARGUMENT);
        return options;
    }

    private static String yandexDriverPath() {
        String pathFromProperty = System.getProperty(YANDEX_DRIVER_PATH_PROPERTY);
        if (pathFromProperty != null) {
            return pathFromProperty;
        }
        return isWindows() ? "drivers/yandexdriver.exe" : "drivers/yandexdriver";
    }

    private static String yandexBinaryPath() {
        String pathFromProperty = System.getProperty(YANDEX_BINARY_PATH_PROPERTY);
        if (pathFromProperty != null) {
            return pathFromProperty;
        }
        if (isWindows()) {
            return System.getenv("LOCALAPPDATA") + "\\Yandex\\YandexBrowser\\Application\\browser.exe";
        }
        if (isMac()) {
            return "/Applications/Yandex.app/Contents/MacOS/Yandex";
        }
        return "/usr/bin/yandex-browser";
    }

    private static boolean isWindows() {
        return operatingSystem().contains("win");
    }

    private static boolean isMac() {
        return operatingSystem().contains("mac");
    }

    private static String operatingSystem() {
        return System.getProperty("os.name").toLowerCase();
    }
}
