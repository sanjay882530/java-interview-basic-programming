package com.example;

public class FinallyBlockExceptionTest {
	public static void main(String[] args) {
		try {
			System.out.println("Executing try block");
			throw new NullPointerException("Exception from try");
		} catch (NullPointerException e) {
			System.out.println("Caught: " + e.getMessage());
			// If another exception is thrown here or in finally:
		} finally {
			System.out.println("Executing finally block");
			// This exception replaces any previous exception!
			throw new RuntimeException("Exception from finally");
		}
	}
}
