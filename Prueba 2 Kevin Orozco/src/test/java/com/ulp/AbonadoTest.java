package com.ulp;

import java.time.LocalDate;
import org.junit.*;

import static org.junit.Assert.*;

/**
 *
 * @author juanj
 */

public class AbonadoTest {
   private static Abonado ciu;

    private static int i = 1;

    @BeforeClass
    public static void antesDeTodo() {

        ciu = new Abonado(
                "Anonimus",
                1212);

        System.out.println(
                "INGRESO de abonado del bien");
    }

    @AfterClass
    public static void despuesDeTodo() {

        System.out.println(
                LocalDate.now().minusDays(1)
                + " Modem rotos reparados, Abonados Felices");
    }

    @Before
    public void antes() {

        System.out.println("----------------");
        System.out.println("Test N° " + i++);
    }

    @After
    public void despues() {

        System.out.println("----------------");
    }

    @Test
    public void testValidarPsw() {

        int contra = 123456;

        boolean resultado =
                ciu.validarIngreso(contra);

        assertTrue(resultado);
    }

    @Test
    public void testValidarEmail() {

        String email =
                "abc@xyz.com";

        assertTrue(
                email.contains("@")
                && email.contains(".")
                && email.length() < 20
        );
    }

    @Test
    public void testCambioPass() {

        String newPass = "1234";

        ciu.cambioPassword(newPass);

        assertEquals(
                1234,
                ciu.getPassword());
    }

    @Test(timeout = 30000)
    public void testDelay() {

        ciu.delay(45);
    }

    @Test
    public void testAbonadosDiferentes() {

        Abonado c1 =
                new Abonado(
                        "Juan",
                        1111);

        Abonado c2 =
                new Abonado(
                        "Pedro",
                        2222);

        assertNotSame(
                c1,
                c2);
    }
}