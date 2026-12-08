package com.example.dxc.technology;

public class JavaVersionDynamicCheck {
	
	
	public static void main(String[] args) {
		
		String version=System.getProperty("java.version");
		
		if(version.startsWith("1.7")) {
			
			System.out.print("I am using Java 7");
		}else if(version.startsWith("1.8")) {
			
			System.out.print("I am using Java 8");
		}else if(version.startsWith("11")) {
			
			System.out.print("I am using Java 11");
		}else if(version.startsWith("17")) {
			
			System.out.print("I am using Java 17");
		}
		
		
	}

}
