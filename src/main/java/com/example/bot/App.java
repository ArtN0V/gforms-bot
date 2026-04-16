package com.example.bot;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.time.Duration;

public class App {
    public static Pars pars;

    static {
        try {
            pars = new Pars();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) throws IOException {
        final int respondents = 1000;
        /*Настройки браузера*/
        FirefoxOptions options = new FirefoxOptions();
        /*Создаём WebDriver для Firefox*/
        WebDriver driver = new FirefoxDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://google.com");

        Bot bot = new Bot(driver, wait);

        for (int i = 0; i < respondents; i++) {
            bot.startJob();
            System.out.println(i);
        }

        driver.quit();
    }
}
