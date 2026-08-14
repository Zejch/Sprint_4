import org.junit.Test;
import pages.MainPage;
import static org.junit.Assert.assertTrue;

public class AdditionalTests extends BaseTest{

    // Тест клика на лого Самокат
    @Test
    public void testScooterLogoRedirectsToMainPage() {
        MainPage mainPage = new MainPage(driver, wait);
        mainPage.openMainPage();
        mainPage.clickUpperOrderButton();
        mainPage.clickScooterLogo();
        // Прямая ассерт-проверка, что мы на главной странице
        assertTrue("Клик по логотипу 'Самоката' должен вернуть на главную страницу",
                mainPage.isOnMainPage());
    }

    // Тест клика на лого Яндекс. Тест проваливается, потому что лого открывает дзен, а не яндекс (баг)
    @Test
    public void testYandexLogoOpensYandexMainPage() {
        MainPage mainPage = new MainPage(driver, wait);
        mainPage.openMainPage();
        mainPage.clickYandexLogo();
        // Прямая ассерт-проверка
        assertTrue("Клик на логотип Яндекса должен открывать yandex.ru",
                mainPage.isYandexWindowOpened());
    }

    // Тест неправильного номера заказа
    @Test
    public void testWrongOrderNumberMessageDisplayed(){
        MainPage mainPage = new MainPage(driver, wait);
        mainPage.openMainPage();
        mainPage.clickOrderStatusBtn();
        String wrongOrderNumber = "000";
        mainPage.enterOrderNumberField(wrongOrderNumber);
        mainPage.clickGoBtn();
        // Прямая ассерт-проверка изображения Такого заказа нет
        assertTrue("При вводе неверного номера заказа должна появиться картинка 'Такого заказа нет'",
                mainPage.isNotFoundImageDisplayed());
    }

}
