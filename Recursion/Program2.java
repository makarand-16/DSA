// Tail Recursion

import java.util.*;
class Recursion {

	void numPrint(int num) {

		if(num==0)
			return;

		System.out.println(num);
		numPrint(--num);
	}

	public static void main(String args[]) {
	
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number:");
		int num = sc.nextInt();

		System.out.println("Start main");
		
		Recursion obj = new Recursion();
		obj.numPrint(num);

		System.out.println("End main");
	}
}	
