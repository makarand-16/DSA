// Non-tail Recursion

import java.util.*;
class Recursion {

	void printNum(int num) {

		if(num==0)
			return;

		printNum(--num);
		System.out.println(num);
	}

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number:");
		int num = sc.nextInt();

		System.out.println("Start main");

		Recursion obj = new Recursion();
		obj.printNum(num);
		
		System.out.println("End main");
	}
}
