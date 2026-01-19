
package com.training.streamsample;
import java.util.function.Predicate;
public class PredicateImpl implements Predicate{
	
	public boolean test(Object  o){
		Double d =(Double)o;
		
		boolean b=false;
		if(d>100){
		b= true;
		}
		return b;
	}

}
