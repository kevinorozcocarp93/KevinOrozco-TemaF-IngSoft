package com.ulp;

import java.util.Arrays;
import java.util.Collection;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class ParameterABOTest {
    private String email;
    private boolean esperado;

    public ParameterABOTest(
            String email,
            boolean esperado) {

        this.email = email;
        this.esperado = esperado;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> datos() {

        return Arrays.asList(new Object[][]{

                {"abc@xyz.com", true},
                {"correo@gmail.com", true},
                {"sinarroba.com", false},
                {"correo@", false},
                {"correo.com", false}

        });
    }

    @Test
    public void testValidarEmail() {

        boolean resultado =
                email.contains("@")
                && email.contains(".")
                && email.length() < 20;

        assertEquals(
                esperado,
                resultado);
    }
}

