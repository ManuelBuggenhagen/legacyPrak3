package datamodel.employee;

import datamodel.contracts.Contract;

import java.time.LocalDate;
import java.time.Period;


public class ShiftEmployee extends Employee implements DateConstants {


    public static final int EXTRADAYS_FOR_SHIFTERS = 2;

    protected ShiftEmployee(int id, Contract contract) {
        super(id, contract);
    }

    @Override
    public int getWorkingDaysPerWeek() {
        return contract.getWorkingDaysPerWeek();
    }

    @Override
    public double remainingVacationDays(LocalDate date) {

        int maxVacationDays = WORKING_DAYS_PER_WEEK * Employee.BUSINESSDAYS_PER_WEEK / Employee.BUSINESSDAYS_PER_MONTH + EXTRADAYS_FOR_SHIFTERS;

        if (date.getYear() == contract.getStartDate().getYear()) {
            Period diff = Period.between(date.withDayOfMonth(date.lengthOfMonth()), contract.getStartDate().withDayOfMonth(FIRSTDAY_OF_MONTH));
            int monthInCompany = diff.getMonths();

            if (monthInCompany <= HALF_YEAR) {
                maxVacationDays = maxVacationDays * monthInCompany / MONTH_IN_YEAR;
            }
        }

        if (date.getYear() == contract.getEndDate().getYear()) {
            if (contract.getEndDate().isAfter(CUT_DATE.withYear(date.getYear()))) {
                maxVacationDays = maxVacationDays * contract.getEndDate().getMonthValue() / MONTH_IN_YEAR;
            }
        }

        return maxVacationDays - currentUsedHolidays;
    }

    @Override
    public boolean isWorkingDay(LocalDate date) {
        return date.getDayOfWeek().getValue() <= getWorkingDaysPerWeek();
    }
}
