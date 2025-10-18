package com.assessment.calculator;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class StringCalculatorTest {
	@Test
    public void returnsZeroForEmptyString() {
        assertEquals(0, new StringCalculator().add(""));
    }
	
	@Test
    public void returnsSumForSingleNumber() {
        assertEquals(1, new StringCalculator().add("1"));
    }
	
	@Test
    public void returnsSumForTwoNumbers() {
        assertEquals(3, new StringCalculator().add("1,2"));
    }
	
	@Test
	public void returnsSumForAnyAmountOfNumbers() {
	    assertEquals(10, new StringCalculator().add("1,2,3,4"));
	}
}
