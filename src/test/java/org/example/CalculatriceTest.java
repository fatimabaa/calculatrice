package org.example;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CalculatriceTest {


    Calculatrice caluculatrice= new Calculatrice();
    @Test
    public void testAddition()
    {
        assertEquals(5,caluculatrice.addition(2,3));
    }

    public void testSubtraction()
    {
        assertEquals(1,caluculatrice.subtraction(3,2));
    }

    @Test
    public void testMultiplication()
    {
        assertEquals(6,caluculatrice.multiplication(2,3));
    }

    public void testDivision()
    {
        assertEquals(2,caluculatrice.division(6,3));
    }
}
