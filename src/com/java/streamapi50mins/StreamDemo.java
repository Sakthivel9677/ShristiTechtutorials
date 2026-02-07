package com.java.streamapi50mins;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamDemo {
	public static void main(String[] args) {
//		Predicate<String> pred=(str)->{
//			if(str.length()>5)return true;
//			else return false;
//			};
//			System.out.println(pred.test("Welcome"));
		
		
		Consumer<String> con=(str)->System.out.println(str);
		con.accept("Hello");

		List<String> names= Arrays.asList("John","James","Tom","Jo","Raj","Venky");
	Function<String,Integer> fun=(str)-> str.length();
		System.out.println(fun.apply("hello"));
//		Stream<String> stream = names.stream();
//		System.out.println(stream);
		names.stream().filter(str->str.startsWith("J")).limit(3).skip(2).sorted().forEach(str->System.out.print(str));
		
		names.stream().filter(str->str.startsWith("J")).map(str->str.length()).sorted().forEach(num->System.out.println(num));
		
		//Terminal operation
		Iterator<Integer> nums = names.stream().filter(str->str.startsWith("J")).map(str->str.length()).sorted().iterator();
		while(nums.hasNext()) {
			Integer num=nums.next();
			System.out.println(num);
		}
		
		//collect
	List<String> list=names.stream().filter(str->str.length()>2).map(str->str.toUpperCase()).sorted().collect(Collectors.toList());
	                //terminal above code
	//terminal
	list.forEach(str->System.out.println(str));
	System.out.println(list);
	}

}
