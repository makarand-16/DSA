// print the sum of digit.

import java.util.*;
class SumOfDigit {

	int sumofDigit(int num) {

		if(num==0)
			return 0;

		return num%10 + sumofDigit(num/10);
	}

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("enter number:");
		int num = sc.nextInt();

		SumOfDigit obj = new SumOfDigit();
		int ret = obj.sumofDigit(num);

		System.out.println(ret);
	}
}
