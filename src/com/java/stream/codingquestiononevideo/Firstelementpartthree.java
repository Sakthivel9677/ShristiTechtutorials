package com.java.stream.codingquestiononevideo;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Firstelementpartthree {
	public static void main(String[] args) {
		List<String> fruits=Arrays.asList("apple","orange","pineapple","berry","strawberrry","kiwi","berryr","kiwi");
		
//		Optional<String> optstr = 
		String str1 = fruits.stream().filter(str->str.startsWith("z")).findFirst().get();
		System.out.println(str1.toUpperCase());
		
//		if(optstr.isPresent()) {
//			String val= optstr.get();
//			System.out.println(val);
//		}
	}

}
