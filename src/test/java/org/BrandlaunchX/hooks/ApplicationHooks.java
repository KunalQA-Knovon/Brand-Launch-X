package org.BrandlaunchX.hooks;

import io.cucumber.java.*;
import org.BrandlaunchX.base.BaseTest;
import org.BrandlaunchX.utils.SharedState;

public class ApplicationHooks extends BaseTest {

    private SharedState state;

    @BeforeAll
    public static void beforeAllScenarios() {
        setupDriver();
    }

    @Before
    public void setUp() {
        state = new SharedState();
    }

    public SharedState getState() {
        return state;
    }

    @AfterAll
    public static void afterAllScenarios() {
        quitDriver();
    }

}
