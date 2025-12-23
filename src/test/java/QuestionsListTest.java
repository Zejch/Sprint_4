import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import pages.MainPage;
import java.util.Arrays;
import java.util.Collection;
import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.MatcherAssert.assertThat;

@RunWith(Parameterized.class)
public class QuestionsListTest extends BaseTest{

    // Поля для параметризации
    private final int questionIndex;
    private final String expectedTextFragment;

    // Конструктор для параметризации
    public QuestionsListTest(int questionIndex, String expectedTextFragment) {
        this.questionIndex = questionIndex;
        this.expectedTextFragment = expectedTextFragment;
    }

    // Массивы данных  для параметризации
    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
                {0, "Сутки — 400 рублей"},
                {1, "Пока что у нас так"},
                {2, "Допустим, вы оформляете заказ на 8 мая"},
                {3, "Только начиная с завтрашнего дня"},
                {4, "Пока что нет"},
                {5, "Самокат приезжает к вам с полной зарядкой"},
                {6, "Да, пока самокат не привезли"},
                {7, "Да, обязательно. Всем самокатов"}
        });
    }

    @Test
    public void testQuestionAnswerAccordanceVisible() {
        MainPage mainPage = new MainPage(driver, wait);
        mainPage.openMainPage();
        // Закрыли дурацкий баннер с куками
        mainPage.closeCookieBannerIfPossible();
        // Клик по вопросу с индексом 0-7
        mainPage.clickQuestionBtn(questionIndex);
        // Получаем текст ответа, в метод getAnswerTextVisible встроена проверка видимости-раскрытия
        String actualText = mainPage.getAnswerTextVisible(questionIndex);
        // Прямая ассерт-проверка, что текст ответа 0-7 содержит ожидаемую фразу
        assertThat("Ответ #" + questionIndex + " должен содержать текст: " + expectedTextFragment,
                actualText,
                containsString(expectedTextFragment));
    }

}
