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
	
	@Test
	public void returnsSumToHandlesNewLineDelimiters() {
	    assertEquals(6, new StringCalculator().add("1\n2,3"));
	}

	@Test
	public void returnsSumToHandlesMultipleNewLinesAndCommas() {
	    assertEquals(10, new StringCalculator().add("1\n2\n3,4"));
	}

	@Test
	public void returnsSumToHandlesLeadingAndTrailingNewLines() {
	    assertEquals(6, new StringCalculator().add("\n1,2\n3\n"));
	}

}
