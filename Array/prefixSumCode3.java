
/*
  - Given an Array A of N integer.
  -Construct prefix sum of Array in the given array itself.
  -Return an array of integer denoting the prefix sum of the given.

  Problem COnstrain:

  1 <= N <= 10^5
  1 <= A[i] <= 10^3

  Example Input:

  Input: A = [1,2,3,4,5]
  Output: [1,3,6,10,15]

  Input: A = [4,3,2]
  Output: [4,7,9]               */

// BRUTE FORCE APPROACH:

import java.util.*;
class ArrayDemo {

        static int[] prefixSum(int arr[]) {

		int prefArr[] = new int[arr.length];

		prefArr[0] = arr[0];

		for(int i=1;i<prefArr.length;i++) {

			prefArr[i] = prefArr[i-1] + arr[i];
		}

		return prefArr;
	}

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Array Size:");
		int N = sc.nextInt();

		int arr[] = new int[N];

		System.out.println("Enter Array elements:");

		for(int i=0;i<N;i++) {

			arr[i] = sc.nextInt();
		}

		int arr1[] = prefixSum(arr);

	        for(int i =0;i<N;i++) {

			 arr[i] = arr1[i];
		}

		for(int i=0;i<N;i++) {

			 System.out.println(arr[i]);
		}
	}
}









 
