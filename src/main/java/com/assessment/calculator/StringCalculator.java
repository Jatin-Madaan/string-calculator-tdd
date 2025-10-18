package com.assessment.calculator;

import java.util.Arrays;

public class StringCalculator {
	public int add(String numbers) {
		
		if (numbers == null || numbers.isEmpty())
			return 0;
		if(!numbers.contains(",") && numbers.matches("\\d")) {
			int ans = Integer.parseInt(numbers);
			return ans;
		}
		
		String[] nums = numbers.split(",|\n");
		
		return Arrays.stream(nums).filter(num -> num != null && !num.isEmpty()).map(num -> Integer.parseInt(num)).reduce(0, (a, b) -> a + b);
	}
}
