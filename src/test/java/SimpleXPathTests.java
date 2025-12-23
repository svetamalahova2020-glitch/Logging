import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.withText;
import static com.codeborne.selenide.Selenide.*;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

public class SimpleXPathTests {
    @Test
    void testPageH1() {
        open("https://slqamsk.github.io/tmp/xPath01.html");
        $x("//p").shouldHave(text("Это обычный параграф текста."));
        $x("//h1").shouldHave(text("Учебная страница для XPath"));
    }
    @Test
    void testSpecialParagraph(){
        open("https://slqamsk.github.io/tmp/xPath01.html");
        $x("//p[@class='special-paragraph']").shouldHave(text("Этот параграф особенный - он единственный на странице с таким классом."));
        $x("//p[@class='info-text']").shouldHave(text("Это первый информационный текст."));
        }
    @Test
    void testInfoTextsCount(){
        open("https://slqamsk.github.io/tmp/xPath01.html");
        $x("//p[@class='info-text']").shouldHave(text("Это первый информационный текст."));
        $x("//p[@class='info-text'][2]").shouldHave(text("Это второй информационный текст."));
        $x("//p[@class='info-text'][3]").shouldHave(text("Это третий информационный текст."));
        }
    @Test
    void testExternalLinks(){
        open("https://slqamsk.github.io/tmp/xPath01.html");
        $x("//a[@class='external-link'][1]").shouldHave(text("Внешняя ссылка (Example)"));
        $x("//a[@class='external-link'][2]").shouldHave(text("Внешняя ссылка (Google)"));
    }
    @Test
    void testGeograf (){
        open("https://slqa.ru/cases/xPathSimpleForm");
        $(withText("Москва")).shouldHave(text("250 единиц"));
        $x("//*[contains(., 'Питер')]").shouldHave(text("180 единиц"));
        $x("//*[starts-with(.,'Казахстан')]").shouldHave(text("площадь 2 724 902"));
    }
    @Test
    void testOrderPizzas (){
        open("https://slqamsk.github.io/tmp/xPath01.html");
        $(By.id("pizza2")).click();
        $(By.id("pizza4")).click();
        $x("//*[contains(., 'Пепперони')]").shouldBe(visible);
        $x("//*[contains(., 'Четыре сыра')]").shouldBe(visible);
        }
}
