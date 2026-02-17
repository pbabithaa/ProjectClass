package org.emp;

public class ForSwitch {
	
	//switch goes directly to the key 
	//if break is not used after meeting the satisfying condition all lines will be executed 
	//switch is not called as method but can be said as block
	public static void main (String[] args) {
		
		int day = 3 ; //Expression in switch
		
		switch (day) {
		
		case 1:		
		System.out.println("Monday");
		break;
		
		case 2:		
			System.out.println("Tuesday");
			break;
		case 3:		
			System.out.println("Wednesday");
			//break;
			
		case 4:		
			System.out.println("Thursday");
			break;
			
		case 5:		
			System.out.println("Friday");
			break;
		
	}
		

	}
}