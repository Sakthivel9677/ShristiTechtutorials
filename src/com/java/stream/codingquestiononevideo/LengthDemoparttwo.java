package com.java.stream.codingquestiononevideo;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

//2.//Get the list of Strings where teb length of each element is > 5 and get the count
public class LengthDemoparttwo {
public static void main(String[] args) {
//	Predicate<String> pred=str->{
//		if(str.length()>5) return true;
//		else return false;
//	};
	List<String> fruits=Arrays.asList("apple","orange","pineapple","berry","strawberrry","kiwi","berryr","kiwi");
	
	fruits.stream().filter(str->str.length()>5).forEach(System.out::println);
	System.out.println("Remove duplicate from list");
	fruits.stream().distinct().forEach(System.out::println);
	
	System.out.println("Filter by word");
	fruits.stream().filter(str->str.contains("w")).forEach(System.out::println);
	
	System.out.println("Rmove words starting with b");
	fruits.stream().filter(str->str.startsWith("b")).forEach(System.out::println);
	
	
	
	
}
}
