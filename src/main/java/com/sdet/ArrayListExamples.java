package com.sdet;

import java.util.ArrayList;

public class ArrayListExamples {

	public static void main(String[] args) {
		
		ArrayList a1=new ArrayList();
	a1.add("red");
	a1.add("Yellow");
	a1.add("Orange");
	a1.add("Blue");
	a1.add("Violent");
	System.out.println(a1);
	ArrayList a2=new ArrayList(a1);
	System.out.println(a2);
		
		
	a1.trimToSize();
	System.out.println(a1);
		
	}

}
