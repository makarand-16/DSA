// Print number from 1 to N.


import java.util.*;
class NumPrint {

	void numberPrint(int num) {

		if(num==0)
			return;

		numberPrint(num-1);
		System.out.println(num);
	}

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number:");
		int num = sc.nextInt();

		NumPrint obj = new NumPrint();
		obj.numberPrint(num);
	}
}

