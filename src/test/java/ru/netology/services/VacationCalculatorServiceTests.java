package ru.netology.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;


public class VacationCalculatorServiceTests {
    @ParameterizedTest
    @CsvSource({
            "3, 10000, 3000, 20000",
            "2, 100000, 60000, 150000"
    })
    void testVacationCalculation(int expected, int income, int expenses, int threshold) {
        VacationCalculatorService sut = new VacationCalculatorService();
        int actual = sut.calculateVacationMonthsCount(income, expenses, threshold);
        Assertions.assertEquals(expected, actual);
    }
}
