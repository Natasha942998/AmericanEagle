package AeCartPaypalTest;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;
import static org.openqa.selenium.bidi.script.LocalValue.setValue;

public class AeCartPaypalTest {

    @Test
    void addJeansToCartAndVerifyPayPal() {


            Configuration.browser = "chrome";

            ChromeOptions options = new ChromeOptions();
            options.addArguments("--disable-extensions");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--headless"); // убрать, если нужен UI

            Configuration.browserCapabilities = options;

            Configuration.pageLoadTimeout = 120000;


            //  Открытие сайта
            open("https://www.ae.com");
           // $("._logo_16vpak _ae_16vpak").shouldHave(Condition.text("American Eagle"));

            // 2. Принятие куки (баннер с классом cc-window)
            $(".cc-window.cc-banner")
                    .find(".cc-btn.cc-allow")
                    .click();


            // Поиск "jeans" через поле Search
            $("button.btn-link.qa-btn-search-cta._search-cta_289myx")
                    .click();

            $(".modal-dialog").shouldBe(visible, Duration.ofSeconds (10));

            $("#modal-ember125").shouldBe(visible, Duration.ofSeconds (10))
                    .setValue("jeans")
                    .pressEnter();

            $$("article.product-card a").first().click(); // Переход на страницу товара

            //  Выбор размера (первый доступный)
            $("button.dropdown-toggle._dropdown-toggle_172ryf").click();
            $$("span.dropdown-text").first().click();

            //  Добавление в корзину
            $("button.btn.btn-primary.qa-btn-add-to-bag.btn-block").click();

            // Ожидание окна "Added to bag!"
            $("#modal-ember393")
                    .shouldBe(visible)
                    .find("h2.modal-title")
                    .shouldHave(Condition.exactText("Added to bag!"));

            // Закрытие окна через крестик
            $("#modal-ember393")
                    .find("button.btn-close.sidetray-close-button.qa-btn-cancel")
                    .click();

            $("#modal-ember393").shouldNotBe(visible);

            // Переход в корзину
            $(". _bag-indicator_11fnbl._bag-indicator_20g0j1").click();


            // Проверка заголовка корзины
            $("h1.page-header.text-bold.text-capitalize.qa-page-header._page-header_1dnskc")
                    .shouldHave(Condition.exactText("Shopping Bag"));

            // Проверка количества товаров (должно быть 1)
            $$("article.cart-item").should(size(1));

            //  Поиск и клик по кнопке PayPal
            $(".paypal-button-row.paypal-button-layout-horizontal.paypal-button-color-white")
                    .shouldBe(visible)
                    .click();

            // Ожидание открытия окна PayPal
            $(byText("PayPal")).shouldBe(visible);
        }
    }