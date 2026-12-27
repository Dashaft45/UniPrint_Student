package ru.uniprint;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PrintServiceValidationTest {
    private PrintService service;

    @BeforeEach
    void setUp() {
        service = new PrintService();
        service.clearHistory();
    }

    @Test
    void rejectsZeroPages() {
        assertThrows(IllegalArgumentException.class,
            () -> service.submit("BW", 0, "STAFF", false, false));
    }

    @Test
    void rejectsTooManyPages() {
        assertThrows(IllegalArgumentException.class,
            () -> service.submit("BW", 501, "STAFF", false, false));
    }

    @Test
    void rejectsNullType() {
        assertThrows(IllegalArgumentException.class,
            () -> service.submit(null, 10, "STAFF", false, false));
    }

    @Test
    void rejectsUnknownType() {
        assertThrows(IllegalArgumentException.class,
            () -> service.submit("PHOTO", 10, "STAFF", false, false));
    }

    @Test
    void rejectsUnknownCustomer() {
        assertThrows(IllegalArgumentException.class,
            () -> service.submit("BW", 10, "VIP", false, false));
    }

    @Test
    void studentDiscountAppliesOnlyToPrintForColorUrgent() {
        // 10*15 = 150; скидка 10% только на печать => 135; + срочность 100 => 235
        String result = service.submit("COLOR", 10, "STUDENT", true, false);
        assertTrue(result.startsWith("OK:"));
        assertEquals(235.0, Double.parseDouble(result.substring(3)), 0.000001);
    }

    @Test
    void invalidRequestIsNotStoredInHistory() {
        int before = service.allOrders().size();
        assertThrows(IllegalArgumentException.class,
            () -> service.submit("BW", 0, "STAFF", false, false));
        assertEquals(before, service.allOrders().size());
    }

    @Test
    void errorIsReportedExplicitlyNotAsOk() {
        assertThrows(IllegalArgumentException.class,
            () -> service.submit(null, 10, "STAFF", false, false));
    }
}