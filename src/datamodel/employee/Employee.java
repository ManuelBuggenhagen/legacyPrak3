package datamodel.employee;

import datamodel.contracts.Contract;

import java.time.LocalDate;
import java.util.Date;

public abstract class Employee {

    public static final int BUSINESSDAYS_PER_WEEK = 6;
    public static final int BUSINESSDAYS_PER_MONTH = 24;
    
    private int id;
    private String firstName;
    private String lastName;
    private String email;

    protected Contract contract;
    protected double currentUsedHolidays = 0.0;

    protected Employee(int id, Contract contract) {
        this.id = id;
        this.contract = contract;
    }

    public abstract int getWorkingDaysPerWeek();

    public abstract double remainingVacationDays(LocalDate date);


    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Contract getContract() {
        return contract;
    }

    public abstract boolean isWorkingDay(LocalDate date);
}
