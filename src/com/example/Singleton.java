package com.example;

class Singleton{

	  private static Singleton instance;
		private Singleton(){
		
		System.out.println("Default constructor call");
		
		}
		
		
		public static Singleton getInstance(){
		
		 if(instance==null){
		 
		 instance=new Singleton();
		 return instance;
		 }
		 return instance;
		}
	  public static void doSomething(){
	  
	  System.out.println("Something method call");
	  }

	}
