package com.java.stream.codingquestiononevideo;

import java.util.Arrays;
import java.util.List;

public class ReverseStringseven {

	public static void main(String[] args) {
		List<String> fruits=Arrays.asList("apple","orange","pineapple","berry","strawberrry","kiwi","berryr","kiwi");
		
		fruits.stream().map(str->new StringBuffer(str).reverse()).forEach(System.out::println);
	}
}
