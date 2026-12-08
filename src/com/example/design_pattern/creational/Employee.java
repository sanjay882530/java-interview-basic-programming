package com.example.design_pattern.creational;

public class Employee {

	private int id;
	private String name;

	public Employee(Builder builder) {
		this.id=builder.id;
		this.name=builder.name;
	}
	
	public int getId() {
		return id;
	}
	
	
	public String getName() {
		return name;
	}
	
	
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + "]";
	}





	public static class Builder {

		private int id;
		private String name;

		public Builder(int id) {
			this.id = id;
		}

	   Builder name(String name) {

			this.name = name;
			return this;
		}

		public Employee build() {
			return new Employee(this);
		}

	}

}
