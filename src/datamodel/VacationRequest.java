package datamodel;

import datamodel.employee.Employee;

import java.time.LocalDate;

public class VacationRequest {
    private Employee employee;
    private LocalDate startDate;
    private LocalDate endDate;

    private boolean isSubjectToApproval;
    private boolean isPaidLeave;

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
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

    public boolean isSubjectToApproval() {
        return isSubjectToApproval;
    }

    public void setSubjectToApproval(boolean subjectToApproval) {
        isSubjectToApproval = subjectToApproval;
    }

    public boolean isPaidLeave() {
        return isPaidLeave;
    }

    public void setPaidLeave(boolean paidLeave) {
        isPaidLeave = paidLeave;
    }
}
