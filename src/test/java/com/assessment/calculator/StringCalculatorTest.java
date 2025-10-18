package com.assessment.calculator;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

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
	
	@Test
	public void returnsSumWithCustomSemicolonDelimiter() {
	    assertEquals(3, new StringCalculator().add("//;\n1;2"));
	}

	@Test
	public void returnsSumWithCustomPipeDelimiter() {
	    assertEquals(6, new StringCalculator().add("//|\n1|2|3"));
	}

	@Test
	public void returnsSumWithCustomHashDelimiter() {
	    assertEquals(10, new StringCalculator().add("//#\n2#3#5"));
	}

	@Test
	public void returnsSumWithCustomDelimiterIncludingCommaAndNewLine() {
	    assertEquals(10, new StringCalculator().add("//;\n1;2\n3,4"));
	}
	
	@Test
	public void testAddThrowsExceptionOnSingleNegativeNumber() {
	    Exception exception = assertThrows(IllegalArgumentException.class, () -> {
	    	new StringCalculator().add("1,-2,3");
	    });
	    assertEquals("negative numbers not allowed -2", exception.getMessage());
	}

	@Test
	public void testAddThrowsExceptionOnMultipleNegativeNumbers() {
	    Exception exception = assertThrows(IllegalArgumentException.class, () -> {
	    	new StringCalculator().add("-1,2,-3");
	    });
	    assertEquals("negative numbers not allowed -1,-3", exception.getMessage());
	}

	@Test
	public void testAddThrowsExceptionOnAllNegativeNumbers() {
	    Exception exception = assertThrows(IllegalArgumentException.class, () -> {
	    	new StringCalculator().add("-1,-2,-3");
	    });
	    assertEquals("negative numbers not allowed -1,-2,-3", exception.getMessage());
	}

	@Test
	public void testAddNoExceptionForNoNegatives() {
	    assertEquals(6, new StringCalculator().add("1,2,3"));
	}
	@Test
	public void testAddNumberGreaterThan1000ShouldeIgnored() {
	    assertEquals(2, new StringCalculator().add("2,1001"));
	}
	
	@Test
	public void testAddWithLongDelimiter() {
	    assertEquals(6, new StringCalculator().add("//[***]\n1***2***3"));
	}


	@Test
	public void testAddWithLongDelimiterAndMixedNumbers() {
	    assertEquals(12, new StringCalculator().add("//[!!!]\n2!!!4!!!6"));
	}

	@Test
	public void testAddWithLongDelimiterAndSingleNumber() {
	    assertEquals(5, new StringCalculator().add("//[***]\n5"));
	}
	
	@Test
	public void testAddWithTwoSingleCharacterDelimiters() {
	    assertEquals(6, new StringCalculator().add("//[*][%]\n1*2%3"));
	}

	@Test
	public void testAddWithThreeDifferentDelimiters() {
	    assertEquals(10, new StringCalculator().add("//[+][*][%]\n2+3*5%0"));
	}

	@Test
	public void testAddWithMultipleNumbersAndDelimiters() {
	    assertEquals(15, new StringCalculator().add("//[;][,][.]\n3;4,5.3"));
	}



}
