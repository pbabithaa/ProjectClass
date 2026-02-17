package org.emp;

public class NestedIfUsage {
	
	public static void main (String[] args) {
		 
		int age = 56; //Initialization
		
		if (age>0) {
			
			if (age>=18) {
				
				System.out.println("your are eligible for voting");
			}
			else {
				System.out.println("you are not eligilbe for voting");
			}
			
		}
		
		else {
			
			System.out.println("All conditions are invalid");
		}
			
	}

}
