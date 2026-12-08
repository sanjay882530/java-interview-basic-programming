package com.example;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class ComprableMainClass {
public static void main(String[] args) {
	
	List<Student> stuList=new ArrayList<>();
	stuList.add(new Student(100, "Sanjay"));
	stuList.add(new Student(87, "Suman"));
	stuList.add(new Student(89, "Ankit"));
	stuList.add(new Student(45, "Aditi"));
	stuList.add(new Student(89, "Aaradhya"));
	stuList.add(new Student(100, "Saswat"));
	//System.out.println(stuList);
	Collections.sort(stuList);
	System.out.println(stuList);
}
}
