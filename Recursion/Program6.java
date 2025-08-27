// Print the sum from 1 to N.

import java.util.*;
class SumOfNum {

	int printSum(int num) {

		if(num==1)
			return 1;

		return num + printSum(--num);
	}		

	public static void main(String ags[]) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number:");
		int num = sc.nextInt();

		SumOfNum obj = new SumOfNum();
		int ret = obj.printSum(num);
		System.out.println(ret);
	}
}
