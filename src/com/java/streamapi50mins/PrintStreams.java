
package com.java.streamapi50mins;

import java.util.Arrays;
import java.util.stream.IntStream;

public class PrintStreams {
	public static void main(String[] args) {
		int [] nums= new int[] {180,200,130,24,650,360};
		IntStream streams=Arrays.stream(nums);
		streams.sum();
		System.out.println("Sum"+Arrays.stream(nums).sum());
		double avg=Arrays.stream(nums).average().getAsDouble();
		System.out.println(avg);
		IntStream.range(100, 201).filter(num->num%2 ==0).forEach(num->System.out.println(num));
		
		
	}

}
