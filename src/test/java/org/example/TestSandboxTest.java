package org.example;

import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class TestSandboxTest {
    private TestSandbox t;

    @BeforeEach
    public void setUp(){
        t= new TestSandbox();
    }

}