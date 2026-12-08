package com.example.collections;

import java.util.Optional;

public class TestUtils {

	public static void main(String[] args) {
		String str = "Sanjay";
		str = "";

		StringBuilder sb = null;
		// sb.append("Anil");
		Optional<StringBuilder> op = Optional.ofNullable(sb);

		if(op.isPresent()) {
			sb.append("anil");
			System.out.println(sb);
		}
		else {
			sb=new StringBuilder("KKK");
			System.out.println(sb);
			
		}

		//System.out.println(op.get());

	}
}
