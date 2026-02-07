package com.java.stream.codingquestiononevideo;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SixDemo {
public static void main(String[] args) {
	List<String> fruits=Arrays.asList("apple","orange","pineapple","berry","strawberrry","kiwi","berryr","kiwi");
	
	String word=fruits.stream().collect(Collectors.joining(","));
	System.out.println(word);
}
}
