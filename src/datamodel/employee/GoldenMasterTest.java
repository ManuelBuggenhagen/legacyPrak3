package datamodel.employee;

import datamodel.contracts.Contract;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;


class GoldenMasterTest {

    private Contract createContract(String startDate, String endDate) {
        Contract c = new Contract();
        c.setStartDate(LocalDate.parse(startDate));
        c.setEndDate(LocalDate.parse(endDate));
        return c;
    }


    private final double EXPECTED_REGULAR_STANDARD = -9.0;
    private final double EXPECTED_SHIFT_STANDARD = -7.0;

    private final double EXPECTED_ENTRY_PRORATED = 0.0;
    private final double EXPECTED_ENTRY_FULL = -5.0;

    private final double EXPECTED_EXIT_PRORATED = -10.0;
    private final double EXPECTED_EXIT_FULL = -9.0;


    // RegularEmployee, Standardfall (volles Jahr)
    @Test
    void testRegularEmployee_StandardCase() {
        Contract contract = createContract("2023-01-01", "9999-12-31");
        Employee emp = new RegularEmployee(1, contract);
        emp.currentUsedHolidays = 10.0;
        LocalDate asOfDate = LocalDate.of(2024, 5, 15);

        double actual = emp.remainingVacationDays(asOfDate);

        System.out.println("Szenario Regular_Standard: " + actual);
        assertEquals(EXPECTED_REGULAR_STANDARD, actual, 0.01);
    }

    // ShiftEmployee, Standardfall (!Bonus!)
    @Test
    void testShiftEmployee_StandardCase() {
        Contract contract = createContract("2023-01-01", "9999-12-31");
        Employee emp = new ShiftEmployee(1, contract);
        emp.currentUsedHolidays = 10.0;
        LocalDate asOfDate = LocalDate.of(2024, 5, 15);

        double actual = emp.remainingVacationDays(asOfDate);

        System.out.println("Szenario Shift_Standard: " + actual);
        assertEquals(EXPECTED_SHIFT_STANDARD, actual, 0.01);
    }

    // Regular, Eintritt im Jahr (anteilig < 6 Monate)
    @Test
    void testRegularEmployee_EntryInYear_Prorated() {
        // Eintritt 01.08.2024, Abfrage 15.10.2024
        // sollte nur 2 Monate berechnen (Aug, Sep) -> (30 * 2 / 12) = 5
        Contract contract = createContract("2024-08-01", "9999-12-31");
        Employee emp = new RegularEmployee(1, contract);
        emp.currentUsedHolidays = 0.0;
        LocalDate asOfDate = LocalDate.of(2024, 10, 15);

        double actual = emp.remainingVacationDays(asOfDate);

        System.out.println("Szenario Regular_Entry_Prorated: " + actual);
        assertEquals(EXPECTED_ENTRY_PRORATED, actual, 0.01);
    }

    // Regular, Eintritt im Jahr → voller Anspruch > 6 Monate
    @Test
    void testRegularEmployee_EntryInYear_Full() {
        // Eintritt 01.03.2024, Abfrage 15.10.2024
        // → sollte vollen Anspruch geben, da > 6 Monate
        Contract contract = createContract("2024-03-01", "9999-12-31");
        Employee emp = new RegularEmployee(1, contract);
        emp.currentUsedHolidays = 5.0; // 5 Tage schon genommen
        LocalDate asOfDate = LocalDate.of(2024, 10, 15);

        double actual = emp.remainingVacationDays(asOfDate);

        System.out.println("Szenario Regular_Entry_Full: " + actual);
        assertEquals(EXPECTED_ENTRY_FULL, actual, 0.01);
    }

    // Regular, Austritt im Jahr (anteilig, nach CUT_DATE)
    @Test
    void testRegularEmployee_ExitInYear_Prorated() {
        // Austritt 31.08.2024 (Annahme CUT_DATE ist 30.06.)
        // sollte anteilig 8 Monate berechnen → (30 * 8 / 12) = 20
        Contract contract = createContract("2020-01-01", "2024-08-31");
        Employee emp = new RegularEmployee(1, contract);
        emp.currentUsedHolidays = 10.0;
        LocalDate asOfDate = LocalDate.of(2024, 5, 15);

        double actual = emp.remainingVacationDays(asOfDate);

        System.out.println("Szenario Regular_Exit_Prorated: " + actual);
        assertEquals(EXPECTED_EXIT_PRORATED, actual, 0.01);
    }

    // Regular, Austritt im Jahr (voller Anspruch, vor CUT_DATE)
    @Test
    void testRegularEmployee_ExitInYear_Full() {
        // Austritt 30.04.2024
        // → sollte vollen Anspruch geben
        Contract contract = createContract("2020-01-01", "2024-04-30");
        Employee emp = new RegularEmployee(1, contract);
        emp.currentUsedHolidays = 10.0;
        LocalDate asOfDate = LocalDate.of(2024, 3, 15);

        double actual = emp.remainingVacationDays(asOfDate);

        System.out.println("Szenario Regular_Exit_Full: " + actual);
        assertEquals(EXPECTED_EXIT_FULL, actual, 0.01);
    }
}