package Test3;

import Task3.FortuneConfig;
import Task3.FortuneCookieFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

/*
В тесте FortuneCookieFactoryTest воспользуйтесь аннотацией @BeforeEach, чтобы перед каждым тестом создавалась новая фабрика.

В тесте shouldIncrementCountByOneAfterOneCookieBaked испеките одну печеньку и проверьте, что количество печенек соответствует 1.

В тесте shouldIncrementCountByTwoAfterTwoCookiesBaked испеките две печеньки и проверьте, что количество печенек соответствует 2.

В тесте shouldSetCounterToZeroAfterResetCookieCreatedCall испеките одну печеньку, проверьте, что количество печенек соответствует 1. После чего сбросьте счётчик и проверьте количество снова — теперь оно должно быть равно 0.
*/


public class FortuneCookieFactoryTest {
    private static FortuneCookieFactory factory;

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

    @BeforeEach
    public void beforeEach() {
        // ваш код
        factory = create(true);
    }

    @Test
    public void shouldIncrementCountByOneAfterOneCookieBaked() {
        // ваш код
        factory.bakeFortuneCookie();
        int expectedAnswer = 1;
        assertEquals(expectedAnswer, factory.getCookiesBaked());
    }
    @Test
    public void shouldIncrementCountByTwoAfterTwoCookiesBaked() {
        // ваш код
        factory.bakeFortuneCookie();
        factory.bakeFortuneCookie();
        int expectedAnswer = 2;
        assertEquals(expectedAnswer, factory.getCookiesBaked());
    }
    @Test
    public void shouldSetCounterToZeroAfterResetCookieCreatedCall() {
        // ваш код
        factory.bakeFortuneCookie();
        int expectedAnswerOne = 1;
        assertEquals(expectedAnswerOne, factory.getCookiesBaked());
        factory.resetCookiesCreated();
        int expectedAnswerZero = 0;
        assertEquals(expectedAnswerZero, factory.getCookiesBaked());
    }
}