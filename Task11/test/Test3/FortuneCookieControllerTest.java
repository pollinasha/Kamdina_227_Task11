package Test3;

import Task3.FortuneConfig;
import Task3.FortuneCookie;
import Task3.FortuneCookieController;
import Task3.FortuneCookieFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FortuneCookieControllerTest {

    private static FortuneCookieController goodFactoryController;
    private static FortuneCookieController badFactoryController;

    public static FortuneCookieFactory create(boolean isPositive) {
        FortuneConfig config = new FortuneConfig(isPositive);
        ArrayList<String> positive = new ArrayList<>();
        positive.add("positive");
        ArrayList<String> negative = new ArrayList<>();
        negative.add("negative");
        return new FortuneCookieFactory(config,
                positive,
                negative
        );
    }

    @BeforeAll
    public static void BeforeAll() {
        // ваш код
        goodFactoryController = new FortuneCookieController(create(true));
        badFactoryController = new FortuneCookieController(create(false));
    }

    @Test
    public void shouldReturnPositiveFortune() {
        // ваш код
        FortuneCookie cookie = goodFactoryController.tellFortune();
        assertEquals("positive", cookie.getFortuneText());
    }

    @Test
    public void shouldReturnNegativeFortune() {
        // ваш код
        FortuneCookie cookie = badFactoryController.tellFortune();
        assertEquals("negative", cookie.getFortuneText());
    }
}