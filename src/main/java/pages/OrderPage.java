package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OrderPage {

    // Поля для конструктора
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Конструктор класса
    public OrderPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Локаторы полей первой части заказа
    // Имя
    private final By nameField = By.xpath(".//input[@placeholder='* Имя']");
    // Фамилия
    private final By surnameField = By.xpath(".//input[@placeholder='* Фамилия']");
    // Адрес
    private final By addressField = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");
    // Метро. Локаторы для выпадающего списка метро вынесены в отдельный метод с подстановкой текста.
    private final By metroField = By.xpath(".//input[@placeholder='* Станция метро']");
    // Телефон
    private final By phoneField = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");
    // Кнопка Далее
    private final By nextButton = By.xpath(".//button[contains(@class, 'Button_Button__ra12g') and text()='Далее']");

    // Локаторы полей второй части заказа
    // Дата. Когда привезти
    private final By dateField = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    // Срок аренды (поле-кнопка). Локаторы для выпадающего списка срока аренды вынесены в отдельный метод с подстановкой текста
    private final By rentalDurationField = By.className("Dropdown-placeholder");
    // Чекбокс черного цвета
    private final By blackColorCheckbox = By.id("black");
    // Чекбокс серого цвета
    private final By greyColorCheckbox = By.id("grey");
    // Поле комментария
    private final By commentField = By.xpath(".//input[@placeholder='Комментарий для курьера']");
    // Кнопка Заказать
    private final By orderFinalButton = By.xpath(".//div[@class='Order_Buttons__1xGrp']/button[text()='Заказать']");
    // Кнопка Да окончательного подтверждения
    private final By confirmYesButton = By.xpath(".//div[contains(@class, 'Order_Modal')]//button[text()='Да']");
    // Окно успешного заказа
    private final By successMessage = By.xpath("//div[contains(@class, 'Order_ModalHeader__3FDaJ') and text()='Заказ оформлен']");

    // Методы для первой части заказа
    // Заполнение имени
    public void enterName(String name) {
        wait.until(ExpectedConditions.elementToBeClickable(nameField)).sendKeys(name);
    }

    // Заполнение фамилии
    public void enterSurname(String surname) {
        wait.until(ExpectedConditions.elementToBeClickable(surnameField)).sendKeys(surname);
    }

    // Заполнение адреса
    public void enterAddress(String address) {
        wait.until(ExpectedConditions.elementToBeClickable(addressField)).sendKeys(address);
    }

    // Выбор станции метро с подстановкой текста (по названию) и клик на том же пункте выпадающего списка
    public void enterAndSelectMetroStation(String metroStationName) {
        wait.until(ExpectedConditions.elementToBeClickable(metroField)).click();
        wait.until(ExpectedConditions.elementToBeClickable(metroField)).sendKeys(metroStationName);
        By metroListStationOption = By.xpath("//*[@class='Order_Text__2broi' and text()='" + metroStationName + "']");
        wait.until(ExpectedConditions.elementToBeClickable(metroListStationOption)).click();
    }

    // Заполнение телефона
    public void enterPhone(String phone) {
        wait.until(ExpectedConditions.elementToBeClickable(phoneField)).sendKeys(phone);
    }

    // Нажатие кнопки Далее
    public void clickNextButton() {
        wait.until(ExpectedConditions.elementToBeClickable(nextButton)).click();
    }

    // Методы для второй части заказа
    // Заполнение даты. Можно было, наверное, просто кликнуть на body, чтобы закрыть календарь, но мне понравилась механика с Keys.) Прикольно.
    public void enterDate(String date) {
        wait.until(ExpectedConditions.elementToBeClickable(dateField)).sendKeys(date + Keys.ENTER);
    }

    // Выбор срока аренды с подстановкой текста в метод.
    public void selectRentalDuration(String rentalDuration) {
        wait.until(ExpectedConditions.elementToBeClickable(rentalDurationField)).click();
        By rentalOptionLocator = By.xpath(".//div[@class='Dropdown-option' and text()='" + rentalDuration + "']");
        wait.until(ExpectedConditions.elementToBeClickable(rentalOptionLocator)).click();
    }

    // Выбор цвета с подстановкой текста в метод.
    public void selectColor(String color) {
        if (color.equals("чёрный")) {
            wait.until(ExpectedConditions.elementToBeClickable(blackColorCheckbox)).click();
        } else {
            wait.until(ExpectedConditions.elementToBeClickable(greyColorCheckbox)).click();
        }
    }

    // Заполнение комментария
    public void enterComment(String comment) {
        wait.until(ExpectedConditions.elementToBeClickable(commentField)).sendKeys(comment);
    }

    // Нажать кнопку Заказать
    public void clickOrderFinalButton() {
        wait.until(ExpectedConditions.elementToBeClickable(orderFinalButton)).click();
    }

    // Нажать подтверждающую кнопку Да
    public void clickConfirmYesButton() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmYesButton)).click();
    }

    // Метод, возвращающий булеан о видимости сообщения об успешном заказе
    public boolean isSuccessMessageVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

}
