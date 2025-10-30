package controller;

import datamodel.VacationRequest;
import datamodel.employee.Employee;

public class HolidayCalculator {

    public static long calculateVacationRequest(VacationRequest vacationRequest) {
        if (vacationRequest == null) {
            throw new NullPointerException("VacationRequest is null");
        }

        if (vacationRequest.getEndDate().isBefore(vacationRequest.getStartDate())) {
            throw new IllegalArgumentException("End date is before start date");
        }

        if (!vacationRequest.isPaidLeave()){
            return 0;
        }

        Employee employee = vacationRequest.getEmployee();
        return vacationRequest.getStartDate().datesUntil(vacationRequest.getEndDate()).filter(employee::isWorkingDay).count();
    }

    public static boolean validateVacationRequest(VacationRequest vacationRequest) {
        if (vacationRequest == null) {
            throw new NullPointerException("VacationRequest is null");
        }

        if (vacationRequest.getEndDate().isBefore(vacationRequest.getStartDate())) {
            throw new IllegalArgumentException("End date is before start date");
        }

        if (!vacationRequest.isSubjectToApproval()){
            return true;
        }

        long neededVacationDays = calculateVacationRequest(vacationRequest);
        return neededVacationDays <= vacationRequest.getEmployee().remainingVacationDays(vacationRequest.getEndDate());
    }
}
