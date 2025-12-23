import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import pages.MainPage;
import pages.OrderPage;
import java.util.Arrays;
import java.util.Collection;
import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class OrderTest extends BaseTest {

    // Поля данных для параметризации
    private final String name;
    private final String surname;
    private final String address;
    private final String metroStationName;
    private final String phone;
    private final String date;
    private final String rentalDuration;
    private final String color;
    private final String comment;
    // Булеан для выбора кнопки Заказать. True - верхняя.
    private final boolean useUpperOrderButton;

    // Конструктор для параметризации
    public OrderTest(String name, String surname, String address, String metroStationName,
                     String phone, String date, String rentalDuration, String color,
                     String comment, boolean useUpperOrderButton) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.metroStationName = metroStationName;
        this.phone = phone;
        this.date = date;
        this.rentalDuration = rentalDuration;
        this.color = color;
        this.comment = comment;
        this.useUpperOrderButton = useUpperOrderButton;
    }

    // Массивы данных для параметризации. Мы изучали несколько другой синтаксис, попроще, но пусть уж будет так.
    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
                // Набор 1: через верхнюю кнопку
                {"Вадим", "Гудим", "ул. Праздничная, 7", "Черкизовская", "84951234567",
                        "11.11.2026", "сутки", "чёрный", "Мне зелёненький, пожалуйста!", true},
                // Набор 2: через нижнюю кнопку
                {"Антон", "Наполеон", "ул. Строителей, 10", "Сокольники", "84999876543",
                        "12.12.2027", "двое суток", "серый", "Заправьте полный бак, еду в Сочи.", false}
        });
    }

    @Test
    public void testSuccessfulOrderSeveralButtonsDataVariants() {
        MainPage mainPage = new MainPage(driver, wait);
        mainPage.openMainPage();
        mainPage.closeCookieBannerIfPossible();

        if (useUpperOrderButton) {
            mainPage.clickUpperOrderButton();
        } else {
            mainPage.clickLowerOrderButton();
        }

        OrderPage orderPage = new OrderPage(driver, wait);
        orderPage.enterName(name);
        orderPage.enterSurname(surname);
        orderPage.enterAddress(address);
        orderPage.enterAndSelectMetroStation(metroStationName);
        orderPage.enterPhone(phone);
        orderPage.clickNextButton();
        orderPage.enterDate(date);
        orderPage.selectRentalDuration(rentalDuration);
        orderPage.selectColor(color);
        orderPage.enterComment(comment);
        orderPage.clickOrderFinalButton();
        orderPage.clickConfirmYesButton();
        // Ассерт-проверка на видимость сообщения об успешном заказе
        assertTrue("Должно быть видно окно с сообщением Заказ оформлен", orderPage.isSuccessMessageVisible());
    }
}