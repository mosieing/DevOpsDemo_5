package ch.zhaw.iwi.devops.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DiscountCalculatorTest {

    private DiscountCalculator calculator;

    @BeforeEach
    public void setUp() {
        calculator = new DiscountCalculator();
    }

    @Test
    public void testNoDiscountBelow100() {
        assertEquals(80.0, calculator.calculateFinalPrice(80.0, false), 0.001);
    }
    @Test
public void testDiscountForAmountAboveOrEqual100() {
    assertEquals(90.0, calculator.calculateFinalPrice(100.0, false), 0.001);
    
}
@Test
public void testNegativeAmountThrowsException() {
    assertThrows(IllegalArgumentException.class, () -> {
        calculator.calculateFinalPrice(-10.0, false);
    });
}
@Test
public void testAdditionalVipDiscount() {
    assertEquals(85.0, calculator.calculateFinalPrice(100.0, true), 0.001);
}
}

