package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MainPage {

    // Поля для конструктора
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Конструктор класса
    public MainPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Локторы верхней и нижней кнопок Заказать
    private final By upOrderBtn = By.xpath("//div[@class='Header_Nav__AGCXC']//button[contains(text(), 'Заказать')]");
    private final By lowOrderBtn = By.xpath("//button[(contains(@class, 'Button_UltraBig__UU3Lp') or contains(@class, 'Button_Middle__1CSJM')) and text()='Заказать']");
    // Локатор кнопки на куки-плашке
    private final By cookieOkBtn = By.id("rcc-confirm-button");
    //Локатор самой куки-плашки для ожидания ее исчезновения
    private final By cookieBanner = By.className("App_CookieConsent__1yUIN");

    // Методы-действия для главной страницы:
    // Открыть страницу
    public void openMainPage(){
        driver.get("https://qa-scooter.praktikum-services.ru/");
    }

    // Закрыть куки-плашку, если она видна. Багованный кусок кода! Не закрывалась никак без использования скрипта! Бесит! 2 часа тут возился.
    public void closeCookieBannerIfPossible() {
        try {
            WebElement cookieButton = wait.until(ExpectedConditions.elementToBeClickable(cookieOkBtn));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cookieButton);
            wait.until(ExpectedConditions.invisibilityOfElementLocated(cookieBanner));
        } catch (Exception e) {}
    }

    // Клик верхней кнопки заказать
    public void clickUpperOrderButton() {
    wait.until(ExpectedConditions.elementToBeClickable(upOrderBtn))
        .click();
}

    // Клик нижней кнопки заказать
    public void clickLowerOrderButton() {
        wait.until(ExpectedConditions.elementToBeClickable(lowOrderBtn))
                .click();
}

    // Методы, возвращающие локаторы вопросов и ответов раскрывающегося списка, дабы не дублировать код.
    // Метод, возвращающий локатор вопроса по индексу 0-7
    private By getQuestionLocator(int questionIndex) {
        return By.id("accordion__heading-" + questionIndex);
    }

    // Метод, возвращающий локатор ответа по индексу 0-7
    private By getAnswerLocator(int questionIndex) {
        return By.cssSelector("#accordion__panel-" + questionIndex + " p");
    }

    // Нажать конкретный пункт выпадающего списка вопросов по индексу 0-7
    public void clickQuestionBtn(int questionIndex){
        wait.until(ExpectedConditions.elementToBeClickable(
                getQuestionLocator(questionIndex)
        )).click();
    }

    // Получить текст ответа выпадающего списка по индексу 0-7 с дополнительной проверкой видимости
    public String getAnswerTextVisible(int questionIndex) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                getAnswerLocator(questionIndex)
        )).getText();
    }

    // Локатор и методы для доп. задания 1. Клик на логотипе Самокат приводит на главную страницу
    // В большом проекте их следовало бы вынести в отдельный класс Shapka, но тут мало, так что пусть здесь лежат
    // Локатор логотипа Самокат
    private final By scooterLogo = By.xpath("//a[@href='/']");

    // Метод-клик по логотипу
    public void clickScooterLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(scooterLogo)).click();
    }

    // Метод, возвращающий булеан на главной ли мы странице
    public boolean isOnMainPage() {
        return "https://qa-scooter.praktikum-services.ru/".equals(driver.getCurrentUrl());
    }

    // Локатор и методы для доп. задания 2. Клик на логотипе Яндекс открывает в новой вкладке окно Яндекса
    // Локатор логотипа Яндекс
    private final By yandexLogo = By.xpath("//a[@href='//yandex.ru']");

    // Клик по логотипу Яндекс
    public void clickYandexLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(yandexLogo)).click();
    }

    // Булеан-метод, пытающийся переключиться на вкладку с Яндексом
    public boolean isYandexWindowOpened() {
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle);
            if ("https://yandex.ru/".equals(driver.getCurrentUrl())) {
                return true;
            }
        }
        return false;
    }

    // Локаторы и методы для доп. задания 4. Про неверный номер заказа
    // Локатор кнопки Статус заказа
    private final By orderStatusBtn = By.className("Header_Link__1TAG7");

    //Локатор поля Введите номер заказа
    private final By orderNumberField = By.cssSelector("input[placeholder='Введите номер заказа']");

    // Локатор кнопки Go
    private final By goBtn = By.xpath("//button[text() = 'Go!']");

    //Локатор изображения Заказ не найден
    private final By notFoundImg = By.cssSelector("img[alt='Not found']");

    // Клик по кнопке Статус заказа
    public void clickOrderStatusBtn() {
        wait.until(ExpectedConditions.elementToBeClickable(orderStatusBtn)).click();
    }

    // Ввод подстановочного номера в поле Введите номер заказа
    public void enterOrderNumberField(String orderNumber) {
        wait.until(ExpectedConditions.elementToBeClickable(orderNumberField)).sendKeys(orderNumber);
    }

    // Клик по кнопке Go
    public void clickGoBtn() {
        wait.until(ExpectedConditions.elementToBeClickable(goBtn)).click();
    }

    // Булеан-метод о том, что изображение Заказ не найден- показывается
    public boolean isNotFoundImageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(notFoundImg)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
