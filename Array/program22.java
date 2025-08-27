/* Given an array of size N. Find the contiguous subarray which has largest sum and return the sum:
 
   Arr = [-2,1,-3,4,-1,2,1,-5,4]
   Output = 6                       */

// Using Kadane's Algorithm

import java.util.*;
class ArrayDemo {

	public static void main(String args[]) {
	
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Array Size:");
		int arr_size = sc.nextInt();

		int arr[] = new int[arr_size];

		System.out.println("Enter Array Elements:");
		for(int i=0;i<arr.length;i++) {

			arr[i] = sc.nextInt();
		}

		int sum = 0;
		int maxSum = Integer.MIN_VALUE;

		for(int i=0;i<arr.length;i++) {

			sum = sum + arr[i];

			if(sum>maxSum)
 				maxSum = sum;

			if(sum<0)
				sum = 0;
		}

		System.out.println("maxSum: "+maxSum);
	}
}
