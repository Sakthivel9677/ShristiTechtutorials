package com.java.stream.codingquestiononevideo;

import java.util.Arrays;
import java.util.List;

public class ListStringWithVowels {
	public static void main(String[] args) {
		List<String> fruits=Arrays.asList("apple","orange","pineapple","berry","strawberrry","kiwi","berryr","kiwi");
		
		fruits.stream().filter(str->str.matches(".*[aeiou].*")).forEach(System.out::println);
	}

}
