package ru.netology;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class CardDeliveryTest {

    @BeforeEach
    void setUp() {
        Configuration.baseUrl = "http://localhost:9999";
        Configuration.browserSize = "1920x1080";
    }

    @Test
    void shouldCompleteDeliveryOrderSuccessfully() {
        open("/");

        String plannedDate = LocalDate.now()
                .plusDays(3)
                .format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));

        $("[data-test-id='city'] input").setValue("Москва");
        $("[data-test-id='date'] input").setValue(plannedDate);
        $("[data-test-id='name'] input").setValue("Иван Иванов");
        $("[data-test-id='phone'] input").setValue("+79991234567");

        $("[data-test-id='agreement']").shouldBe(visible).click();
        $("button.button").click();

        $(".notification__content")
                .shouldBe(visible, java.time.Duration.ofSeconds(15))
                .shouldHave(exactText("Встреча успешно забронирована на " + plannedDate));
    }
}