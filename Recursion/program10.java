// Write a program to print he length of digit in a number.


import java.util.*;
class Recursion {

	static int count = 0;

	void digitCount(int num) {

		if(num==0)
			return;

		 count++;

		 digitCount(num/10); 
	}

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number");
		int num = sc.nextInt();

		Recursion obj = new Recursion();
		 obj.digitCount(num);

		System.out.println("Count: "+Recursion.count);
	}
}
