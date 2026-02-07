package com.java.stream.codingquestiononevideo;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class LongestWordFive {
	public static void main(String[] args) {
		List<String> fruits=Arrays.asList("apple","orange","pineapple","berry","strawberrry","kiwi","berryr","kiwi");
		Optional<String> optstr=fruits.stream().max(Comparator.comparing(String::length));
		optstr.ifPresent(str->System.out.println(str.toUpperCase()));
		
		
	}

}
