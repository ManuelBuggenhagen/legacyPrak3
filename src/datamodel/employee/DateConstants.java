package datamodel.employee;

import java.time.LocalDate;

public interface DateConstants {
    int WORKING_DAYS_PER_WEEK = 5;
    int FIRSTDAY_OF_MONTH = 1;
    int HALF_YEAR = 6;
    int MONTH_IN_YEAR = 12;
    int LASTDAY_OF_JUNE = 30;
    LocalDate CUT_DATE = LocalDate.of(0, HALF_YEAR, LASTDAY_OF_JUNE);
}
