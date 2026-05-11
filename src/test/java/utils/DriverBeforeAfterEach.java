package utils;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public class DriverBeforeAfterEach {
    protected DriverFactory driverFactory;

    @BeforeEach
    public void setUp() {
        driverFactory = new DriverFactory();
        driverFactory.setupDriver();
    }

    @AfterEach
    public void tearDown() {
        if (driverFactory != null) {
            driverFactory.quitDriver();
        }
    }
}