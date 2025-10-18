package com.assessment.calculator;

import java.util.Arrays;
import java.util.regex.Pattern;

public class StringCalculator {
	public int add(String numbers) {
		
		if (numbers == null || numbers.isEmpty())
			return 0;
		if(!numbers.contains(",") && numbers.matches("\\d")) {
			int ans = Integer.parseInt(numbers);
			return ans;
		}
		
		String[] nums = numbers.split(getDelimiter(numbers));
		return Arrays.stream(nums)
				.filter(num -> num != null && !num.isEmpty() && !num.equals("//"))
				.map(num -> Integer.parseInt(num))
				.reduce(0, (a, b) -> a + b);
	}
	
	private String getDelimiter(String numbers) {
		String delimiter = ",|\n"; 
	    String nums = numbers;

	    if (numbers.startsWith("//")) {
	        int delimiterIndex = numbers.indexOf("\n");
	        delimiter = Pattern.quote(numbers.substring(2, delimiterIndex));
	        nums = numbers.substring(delimiterIndex + 1);
	        delimiter = delimiter + "|,|\n"; 
	    }
		return delimiter;
	}
}
