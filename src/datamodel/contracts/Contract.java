package datamodel.contracts;

import java.time.LocalDate;
import java.util.Date;

public class Contract {
    private double salaryPerMonthBrutto;
    private String healthInsuranceCompany;

    private LocalDate startDate;
    private LocalDate endDate;
    private boolean isLimited;

    private String position;

    private WorkingModel workingModel;
    private WorkingLocation workingLocation;

    private int extraHolidaysPerYear;
    private int workingDaysPerWeek;
    private int workingHoursPerDay;
    private Shift shift;

    public String getHealthInsuranceCompany() {
        return healthInsuranceCompany;
    }

    public void setHealthInsuranceCompany(String healthInsuranceCompany) {
        this.healthInsuranceCompany = healthInsuranceCompany;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public boolean isLimited() {
        return isLimited;
    }

    public void setLimited(boolean limited) {
        isLimited = limited;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public WorkingModel getWorkingModel() {
        return workingModel;
    }

    public void setWorkingModel(WorkingModel workingModel) {
        this.workingModel = workingModel;
    }

    public WorkingLocation getWorkingLocation() {
        return workingLocation;
    }

    public void setWorkingLocation(WorkingLocation workingLocation) {
        this.workingLocation = workingLocation;
    }

    public int getExtraHolidaysPerYear() {
        return extraHolidaysPerYear;
    }

    public void setExtraHolidaysPerYear(int extraHolidaysPerYear) {
        this.extraHolidaysPerYear = extraHolidaysPerYear;
    }

    public int getWorkingDaysPerWeek() {
        return workingDaysPerWeek;
    }

    public void setWorkingDaysPerWeek(int workingDaysPerWeek) {
        this.workingDaysPerWeek = workingDaysPerWeek;
    }

    public int getWorkingHoursPerDay() {
        return workingHoursPerDay;
    }

    public void setWorkingHoursPerDay(int workingHoursPerDay) {
        this.workingHoursPerDay = workingHoursPerDay;
    }

    public Shift getShift() {
        return shift;
    }

    public void setShift(Shift shift) {
        this.shift = shift;
    }

    public double getSalaryPerMonthBrutto() {
        return salaryPerMonthBrutto;
    }

    public void setSalaryPerMonthBrutto(double salaryPerMonthBrutto) {
        this.salaryPerMonthBrutto = salaryPerMonthBrutto;
    }

    private boolean isShiftWorker() {
        return this.workingModel == WorkingModel.ShiftWork;
    }

}
