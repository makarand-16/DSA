/* Given an array containing n integers.The problem is to find the sum of the elements of the contiguous subarray having the smallest
   (minimum) sum.

   Examples :

	Input: arr[] = {3,-4,2,-3,-1,7,-5}
	Output:-6

	Input: arr[] = {2,6,8,1,4}
        Output:1                         */


// Group force Approach

import java.util.*;
class ArrayDemo {

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);
	
		System.out.println("Enter array size");
		int arr_size = sc.nextInt();

		int arr[] = new int[arr_size];

		System.out.println("Enter array elements");
		for(int i=0;i<arr_size;i++) {

			arr[i] = sc.nextInt();
		}

		int minSum = Integer.MAX_VALUE;

		for(int i=0;i<arr_size;i++) {

			int sum = 0;

			for(int j=i;j<arr_size;j++) {

			 	sum = sum + arr[j];
			   
				if(sum < minSum)
					minSum=sum;
			}		
		}

		System.out.println("MinSum: "+minSum);
	}
}
