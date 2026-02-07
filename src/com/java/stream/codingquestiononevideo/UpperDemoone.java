package com.java.stream.codingquestiononevideo;

import java.util.Arrays;
import java.util.List;

//1.convert list of Strings to Uppercase ,sort them and print
public class UpperDemoone {
public static void main(String[] args) {
	List<String> fruits=Arrays.asList("apple","orange","pineapple","berry","strawberrry","kiwi","berryr","kiwi");
	fruits.stream()
//	map(str->str.toUpperCase()) 
	.map(String::toUpperCase)
	.sorted().forEach(str->System.out.println(str));
	
}
}
