package com.example.bankmanagement.testA;

import com.example.bankmanagement.BankManagementApplication;
import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

class ArchitectureTest {

    @Test
    void verifyModuleStructure() {
        ApplicationModules
                .of(BankManagementApplication.class)
                .verify();
    }
}
