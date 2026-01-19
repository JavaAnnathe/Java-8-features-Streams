package com.training.streamsample;

import java.util.stream.Stream;

public class StreamCreationAnotherExample {

	public static void main(String[] args) {
		
		Stream<Integer> myStream =Stream.of(1,2,3,4,5,6,7,8,9,10);
		
		//We are using a implementation of functional interface Predicate inside filter() method
		Stream<Integer>  evenNoStream = myStream.filter((i)->i%2==0);
		long noOfElements =evenNoStream.count();
		
		System.out.println("Number of even numbers: "+noOfElements);
		
		

	}

}
