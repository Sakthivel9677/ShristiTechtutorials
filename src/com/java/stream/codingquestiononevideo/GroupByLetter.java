package com.java.stream.codingquestiononevideo;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupByLetter {
	public static void main(String[] args) {
		List<String> fruits=Arrays.asList("apple","orange","pineapple","berry","strawberrry","kiwi","berryr","kiwi");
		
		//group a list of strings by the first letter of ech string using streams
//		a apppl1 o orange  p pineapple,papaya, b bery,s straeberrry
	Map<Character,List<String>> mapword=fruits.stream().collect(Collectors.groupingBy(str->str.charAt(0)));
	mapword.forEach((key,liststr)->{
		System.out.println(key+"\t"+liststr);
	});
		
	//groupo of a list os tring by the length of the string
	fruits.stream().collect(Collectors.groupingBy(String::length)).forEach((keylen,liststr)->{
		System.out.println(keylen+"\t"+liststr);
	});
	
	
	//create map where the key is the first leter of the string
//	and the value is list os string that start with letter usung streams
	Map<Character,List<String>> mapword1=fruits.stream().collect(Collectors.groupingBy(str->str.charAt(str.length()-1)));
	mapword1.forEach((key,liststr)->{
		System.out.println(key+"\t"+liststr);
	});
	
	}

}
