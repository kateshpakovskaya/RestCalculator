package ru.netology.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class VacationCalculatorServiceTests {
    private static final int firstSuiteIncome = 10000;
    private static final int firstSuiteExpenses = 3000;
    private static final int firstSuiteThreshold = 20000;

    private static final int secondSuiteIncome = 100000;
    private static final int secondSuiteExpenses = 60000;
    private static final int secondSuiteThreshold = 150000;

    @Test
    void testVacationCalculationFirstSuite() {
        VacationCalculatorService sut = new VacationCalculatorService();
        int expected = 3;
        int actual = sut.calculateVacationMonthsCount(firstSuiteIncome, firstSuiteExpenses, firstSuiteThreshold);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void testVacationCalculationSecondSuite() {
        VacationCalculatorService sut = new VacationCalculatorService();
        int expected = 2;
        int actual = sut.calculateVacationMonthsCount(secondSuiteIncome, secondSuiteExpenses, secondSuiteThreshold);

        Assertions.assertEquals(expected, actual);
    }
}
