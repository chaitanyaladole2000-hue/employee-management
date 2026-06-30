package com.chaitanya.employeemanagement;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Sanity check: the Spring application context should start
 * without errors (wires controller -> service -> repository correctly).
 */
@SpringBootTest
class EmployeeManagementApplicationTests {

    @Test
    void contextLoads() {
        // If the context fails to start, this test fails.
    }
}
