package com.example.bot;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

public class Bot {
    private final String radioXpath = ".//div[@class='AB7Lab Id5V1']";
    private final String checkboxXpath = ".//div[@class='uHMk6b fsHoPb']";
    private final String mainWindow;

    private final WebDriver driver;
    private final WebDriverWait wait;

    public Bot(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        this.mainWindow = driver.getWindowHandle();
    }

    public void startJob() throws IOException {
        driver.switchTo().newWindow(WindowType.TAB);
        /*Открываем Google Form*/
        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSe7zfj0avbqzSTl3wutZlWLaakPCusvSc2sy3mM0Gey0taVTw/viewform?usp=header");

        checkQwestions();
    }

    private void checkQwestions() throws IOException {
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//div[@role='listitem']") //ges5n
        ));

        List<WebElement> questions = driver.findElements(
                By.xpath("//div[@role='listitem']")
        );

        for (WebElement question : questions) {
            List<WebElement> answers = question.findElements(
                    By.xpath(".//div[@class='nWQGrd zwllIb']")
            );

            List<WebElement> answersMulty = question.findElements(
                    By.xpath(".//div[@class='eBFwI']")
            );

            List<WebElement> answersGroups = question.findElements(
                    By.xpath(".//div[@role='radiogroup']")
            );

            if (!answers.isEmpty()) {
                answerForQwestion(answers, 1, radioXpath);
            } else if (!answersMulty.isEmpty()) {
                answerForQwestion(answersMulty, 3, checkboxXpath);
            } else if (!answersGroups.isEmpty()) {
                for (WebElement group : answersGroups) {
                    List<WebElement> answerGroup = group.findElements(By.xpath(".//div[@class='vd3tt']"));
                    answerForQwestion(answerGroup, 1, radioXpath);
                }
            } else {
                answerTextAnswer(question);
            }
        }

        try {
            Thread.sleep(1000); // ждем секунды
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

//        WebElement nextButton = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//span[text()='Далее']/ancestor::div[@role='button']")
//                )
//        );

        List<WebElement> buttons = driver.findElements(
                By.xpath("//div[@role='button']//span")
        );

        for (WebElement button : buttons) {
            String title = button.getText();
            if (title.contains("Далее")) {
                wait.until(
                        ExpectedConditions.elementToBeClickable(button)
                );
                scrollAndClick(button);

                break;
            }

            if (title.contains("Отправить")) {
                wait.until(
                        ExpectedConditions.elementToBeClickable(button)
                );
                scrollAndClick(button);

                try {
                    Thread.sleep(1500); // ждем секунды
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                driver.close();
                driver.switchTo().window(mainWindow);

                return;
            }
        }

        try {
            Thread.sleep(1500); // ждем секунды
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        checkQwestions();
    }

    private void answerForQwestion(List<WebElement> answers, int count, String tupeXpath) {
        Collections.shuffle(answers); // случайный порядок

        for (int i = 0; i < count; i++) {
            WebElement answer = answers.get(i).findElement(
                    By.xpath(tupeXpath));

            WebElement clickableAnswer = wait.until(
                    ExpectedConditions.elementToBeClickable(answer)
            );

            scrollAndClick(clickableAnswer);
        }
    }

    private void answerTextAnswer(WebElement question) throws IOException {
        String answer = "";
        WebElement title;

        try {
            title = question.findElement(
                    By.xpath(".//div[@role='heading']//span[@class='M7eMe']")
            );
        } catch (Exception e) {
            return;
        }

        String questionText = title.getText().trim();

        if (questionText.contains("Какая у вас ассоциация при фразе “трудовой мигрант”?")) {
            answer = App.pars.get3Words();
        } else if (questionText.contains("Куда бы Вы хотели переехать")) {
            answer = App.pars.getLocation();
        }

        WebElement textField = question.findElement(
                By.xpath(".//input[@class='whsOnd zHQkBf']")); //Xb9hP

        WebElement clickableTextField = wait.until(
                ExpectedConditions.elementToBeClickable(textField)
        );

        scrollAndClick(clickableTextField);

        clickableTextField.sendKeys(answer);
    }

    private void scrollAndClick(WebElement button) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", button
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
    }
}
