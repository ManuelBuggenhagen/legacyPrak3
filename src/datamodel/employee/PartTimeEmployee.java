package datamodel.employee;

import datamodel.contracts.Contract;

import java.time.LocalDate;

public class PartTimeEmployee extends RegularEmployee{

    double[] weekTimeTable = new double[BUSINESSDAYS_PER_WEEK];

    protected PartTimeEmployee(int id, Contract contract) {
        super(id, contract);
    }

    public void setWorktimeForBusinessday(int day, double time) {
        if (day < 0 || day >= BUSINESSDAYS_PER_WEEK) {
            throw new IllegalArgumentException("Invalid day number");
        }

        if (time < 0 || time > 10) {
            throw new IllegalArgumentException("Invalid time range");
        }

        weekTimeTable[day] = time;
    }

    @Override
    public int getWorkingDaysPerWeek() {
        int workdaysPerWeek = 0;
        for(int i=0;i<weekTimeTable.length;i++){
            if(weekTimeTable[i]>0){
                workdaysPerWeek++;
            }
        }
        return workdaysPerWeek;
    }

    @Override
    public boolean isWorkingDay(LocalDate date) {
        int shiftLocalDateToArrayField = date.getDayOfWeek().getValue() - 1;

        if (shiftLocalDateToArrayField < 0 || shiftLocalDateToArrayField > weekTimeTable.length) {
            return false;
        }

        return weekTimeTable[shiftLocalDateToArrayField] > 0;
    }
}
