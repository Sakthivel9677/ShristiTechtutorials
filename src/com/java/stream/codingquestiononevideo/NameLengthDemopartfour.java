package com.java.stream.codingquestiononevideo;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
//Get length of each name in list

public class NameLengthDemopartfour {
public static void main(String[] args) {
	List<String> fruits=Arrays.asList("apple","orange","pineapple","berry","strawberrry","kiwi","berryr","kiwi");
	
	fruits.stream().map(str->str.length()).sorted().forEach(System.out::print);
//	445566911
//	Comparator<T>
	fruits.stream().sorted((o1,o2)->((Integer)o2.length()).compareTo(o1.length())).forEach(System.out::println);
	//above code for lIst of string s in ascending order
	fruits.stream().sorted(Comparator.comparing(String::length)).forEach(System.out::print);
	System.out.println("reverse order");
	//sorted in reverse order
	fruits.stream().sorted(Comparator.comparing(String::length).reversed()).forEach(System.out::print);
	
	
}
}
