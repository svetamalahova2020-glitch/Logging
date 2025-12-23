import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Condition;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Hermitage {

    @Test
    void testRembrand() {
        open("https://www.hermitagemuseum.org");
        $x("//div[@class='header__search']//input[@id='her-search-header-input']").setValue("Рембрандт").submit();
        sleep(2000);
        $x("//span[contains(., 'Рембранд')]").shouldBe(visible);
        }

    @Test
    void testCollection() {
       open("https://www.hermitagemuseum.org");
        $x("//div[contains(.,'Коллекции') and @class='head']/ancestor::a").click();
        assertEquals(title(),"Коллекции. История Эрмитажа");
        sleep(5000);
    }
    @Test
    void test02Tickets() {
        //Открыть страницу сразу с заказом билетов
        open("https://tickets.hermitagemuseum.org/");
        // Кликнуть по первой же кнопке "Купить"
        $x("//button[@class='buy__button']").click();
        // Выбрать время экскурсии 14:00, дату оставляем по умолчанию
        $x("//span[@class='times__time' and text()='14:00']").click();

        // Выбрать 1 человека первой же категории
        $x("//img[@class='minus-plus__icon' and @src='/assets/icons/plus.svg']").click();

        // Заполнить форму
        $x("//input[@name='fio']").setValue("Serg");
        $x("//input[@class='vti__input']").setValue("910999991");
        int random = (int) (Math.random() * 100000) + 1;
        $x("//input[@name='email']").setValue("test" + random + "@mail.ru");
        $x("//input[@name='re_email']").setValue("test" + random + "@mail.ru");

        // Для того чтобы не попадать по гиперссылке, кликаем не по центру элемента, а сдвигаемся на 200 пискселей влево
        $x("//div[@class='text-checkbox' and contains(.,'Согласен с условиями')]")
                .scrollTo()
                .click(ClickOptions.usingDefaultMethod().offset(-200, 0));
        $x("//div[@class='text-checkbox' and contains(.,'Согласен, с тем, что билет, приобретаемый менее чем за 3 дня до даты посещения, может быть возвращен')]")
                .click();
        sleep(2_000);

        //Кликаем по кнопке Заказать
        $x("//button[.='Заказать']").click();
        sleep(2_000);
        $x("//div[contains(., 'Ваш заказ')]").shouldBe(visible);
    }
}




