package com.example;

import java.util.ArrayDeque;
public class SwapNumberWithoutThirdVariable {

	public static void main(String[] args) {
		
		int num=20;
		int num1=30;
		
		num1=num+num1;
		num=num1-num;
		num1=num1-num;
		System.out.println(num + " "+num1);
		
		
		//removed white space new method introduce in java 11 before using trim()
		String s = "  abc  def\t   ";
		  
		s = s.strip();
		  
		System.out.println(s);
		
		
		ArrayDeque<String> seq=new ArrayDeque<>();
		
		seq.add("sanjay");
		seq.add("jyoti");
		seq.add("Aditi");
		seq.add("jhari");
		seq.add("aaradhya");
		String peekFirst = seq.peekLast();
		System.out.println(seq);
		System.out.println("Last Name "+peekFirst);
		
		

	}

}
