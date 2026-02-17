package org.emp;

public class ElseIfUsage {
	
	public static void main(String[] args) {
		
		int mark = 80; //Initialization
		
		if (mark>=95) {
			System.out.println("Your grade is 0");
		}
		else if  (mark>=90) {
			System.out.println("Your grade is A");
		}
		else if  (mark>=80) {
			System.out.println("Your grade is B");
		}
		else if  (mark>=70) {
			System.out.println("Your grade is C");
		}
		
		else if  (mark>=60) {
			System.out.println("Your grade is E");

		}
		
		else {
			System.out.println("Your grade is G");
		}
		
	}

}
