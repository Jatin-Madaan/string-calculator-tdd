package com.assessment.calculator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class StringCalculator {
	public int add(String numbers) {
		
		if (numbers == null || numbers.isEmpty())
			return 0;
		if(!numbers.contains(",") && numbers.matches("\\d")) {
			int ans = Integer.parseInt(numbers);
			if(ans < 1000)
				return ans;
			else
				return 0;
		}
		String[] result = getDelimiter(numbers);
		String[] nums = result[0].split(result[1]);
		List<Integer> negatives = getNegativeNumbers(nums);
		if (!negatives.isEmpty()) {
			throw new IllegalArgumentException("negative numbers not allowed "
					+ negatives.stream().map(String::valueOf).collect(Collectors.joining(",")));
		}

		return Arrays.stream(nums)
				.filter(num -> num != null && !num.isEmpty() && !num.equals("//"))
				.filter(num -> Integer.parseInt(num) < 1000)
				.map(num -> Integer.parseInt(num))
				.reduce(0, (a, b) -> a + b);
	}
	
	private String[] getDelimiter(String numbers) {
		String delimiter = ",|\n"; 
	    String nums = numbers;

//	    if (numbers.startsWith("//")) {
//	        int delimiterIndex = numbers.indexOf("\n");
//	        delimiter = Pattern.quote(numbers.substring(2, delimiterIndex));
//	        nums = numbers.substring(delimiterIndex + 1);
//	        delimiter = delimiter + "|,|\n"; 
//	    }
	    if (numbers.startsWith("//")) {
	        int newlineIndex = numbers.indexOf('\n');

	        // Check for [delimiter] syntax
	        if (numbers.charAt(2) == '[') {
	            int endDelimiter = numbers.indexOf(']', 3);
	            String customDelimiter = numbers.substring(3, endDelimiter);
	            delimiter = Pattern.quote(customDelimiter);
	            nums = numbers.substring(newlineIndex + 1);
	            delimiter += "|,|\n"; // Support default delimiters too
	        } else {
	            // Supports "//;\n" style delimiters
	            String customDelimiter = numbers.substring(2, newlineIndex);
	            delimiter = Pattern.quote(customDelimiter) + "|,|\n";
	            nums = numbers.substring(newlineIndex + 1);
	        }
	    }
		return new String[] { nums, delimiter };
	}
	
	private List<Integer> getNegativeNumbers(String[] numArray){
		List<Integer> negativeNumbers = new ArrayList<>();

	    for (String numStr : numArray) {
	        if (!numStr.isEmpty() && !numStr.equals("//")) {
	            int num = Integer.parseInt(numStr.trim());
	            if (num < 0) {
	                negativeNumbers.add(num);
	            }
	        }
	    }
		return negativeNumbers;
	}
}
