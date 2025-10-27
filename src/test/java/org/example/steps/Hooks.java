package org.example.steps;

import org.example.core.DriverFactory;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
    
    @Before
    public void setUp() {
        DriverFactory.iniciarDriver();
    }

    @After
    public void tearDown() {
        DriverFactory.fecharBrowser();
    }
}
