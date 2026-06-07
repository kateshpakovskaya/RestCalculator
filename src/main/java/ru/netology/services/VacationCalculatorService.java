package ru.netology.services;

public class VacationCalculatorService {

    public int calculateVacationMonthsCount(int income, int expenses, int threshold) {
        int currentBudget = 0;
        int vacationMonthsCount = 0;

        for (int month = 1; month <= 12; month++) {
            if (currentBudget >= threshold) {
                currentBudget -= expenses;
                vacationMonthsCount += 1;
                currentBudget /= 3;
            } else {
                currentBudget += income;
                currentBudget -= expenses;
        }
    }
        return vacationMonthsCount;
}
}
