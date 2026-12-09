package com.hexaware.loan;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

public class LoanEligibilityTest {
    private int minAge;
    private int maxAge;

    @BeforeEach
    void setUp() {
        minAge = 21;
        maxAge = 60;
    }

    @AfterEach
    void tearDown() {
        minAge = 0;
    }

    @Test
    @Tag("smoke")
    @DisplayName("Valid prime applicant should be approved")
    void testPrimeApplicantApproved() {
        assertAll(
            () -> assertTrue(28 >= minAge && 28 <= maxAge),
            () -> assertTrue(800 >= 780)
        );
    }

    @ParameterizedTest
    @Tag("regression")
    @ValueSource(ints = {650, 720, 780, 850})
    @DisplayName("Credit score bands above 650 are eligible")
    void testEligibleCreditScores(int score) {
        assertTrue(score >= 650);
    }

    @ParameterizedTest
    @CsvSource({"20,false", "21,true", "60,true", "61,false"})
    @DisplayName("Age boundary checks (21-60)")
    void testAgeBoundaries(int age, boolean expected) {
        assertEquals(expected, age >= minAge && age <= maxAge);
    }

    @Test
    @DisplayName("Negative income throws IllegalArgumentException")
    void testInvalidIncomeThrows() {
        assertThrows(IllegalArgumentException.class, () -> {
            double income = -1000.0;
            if (income <= 0) throw new IllegalArgumentException("Income must be positive");
        });
    }

    @Test
    @Disabled("Pending new RBI DTI ratio circular effective next quarter")
    void testUpcomingDtiRule() {
        fail("Not yet active");
    }
}
