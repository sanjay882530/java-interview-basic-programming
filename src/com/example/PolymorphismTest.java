package com.example;

public class PolymorphismTest {
	 public static void main(String[] args) {
	        Superclass obj1 = new Superclass();
	        Subclass obj2 = new Subclass();
	        Superclass obj3 = new Subclass();
	        
	        obj1.display();
	        obj2.display(); 
	        
	        obj3.display(); 

}
}
class Superclass {
    public static void display() {
        System.out.println("Static method in Superclass");
    }
}

class Subclass extends Superclass {
    public static void display() {
        System.out.println("Static method in Subclass");
    }
}

   