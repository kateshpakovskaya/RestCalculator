package ru.netology;

import ru.netology.services.VacationCalculatorService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        VacationCalculatorService service = new VacationCalculatorService();
        int vacationMonth = service.calculateVacationMonthsCount(100000, 60000, 150000);
        System.out.printf("Hi" + vacationMonth);
    }
}