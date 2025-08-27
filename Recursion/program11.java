// Write a program to check wheather the number is prime or not.

import java.util.*;
class Recursion {

	int i = 1;
	static int count = 0;

	void primeNumber(int num) {

		if(i>num)
			return;

		if(num%i==0)
			count++;

		i++;

		primeNumber(num);
	}

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number");
		int num = sc.nextInt();

		Recursion obj = new Recursion();

		obj.primeNumber(num);

		if(count==2)
			System.out.println(num+" is prime");
		else
			System.out.println(num+" is not prime");
	}
}
