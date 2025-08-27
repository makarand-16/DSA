// Write a program to find a factorial of a number.

import java.util.*;
class Recursion {

	int i = 1;

	void factNumber(int num) {

		if(i>num) {
		
			System.out.println();
			return;
		}

		if(num%i==0)
			System.out.print(i+" ");

		i++;

		factNumber(num);
	}

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number");
		int num = sc.nextInt();

		Recursion obj = new Recursion();
		obj.factNumber(num);
	}
}
