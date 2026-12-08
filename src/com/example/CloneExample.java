package com.example;

public class CloneExample implements Cloneable{
	
	private String name;
	private String address;
	
	
	public CloneExample(String name, String address) {
		this.address=address;
		this.name=name;
	}
	
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Override
	public CloneExample clone()
	{
		try {
			return (CloneExample) super.clone();
		}catch (CloneNotSupportedException e) {
			throw new AssertionError();
		}
	}
	
	public static void main(String[] args) {
		CloneExample ce=new CloneExample("sanjay", "Kolkata");
		   CloneExample clone = ce.clone();
		   
		   clone.setAddress("Giridih");
		   System.out.println(clone.address+ " "+ clone.name);
		
		
		
	}

}
