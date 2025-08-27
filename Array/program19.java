/* Given an array N.
   print the sum of every single subarray using prefix sum technique. */

import java.util.*;
class ArrayDemo {

	public static void main(String args[]) {

		Scanner sc= new Scanner(System.in);

		System.out.println("Enter array size");
		int arr_size = sc.nextInt();

		int arr[] = new int[arr_size];

		System.out.println("Enter array elements");
		for(int i=0;i<arr.length;i++) {

			arr[i] = sc.nextInt();
		}

		int prefixSum[] = new int[arr.length];

		 prefixSum[0] = arr[0];
		for(int i=1;i<arr.length;i++) {

			prefixSum[i] = prefixSum[i-1] + arr[i];
		}

		for(int i=0;i<arr.length;i++) {


			for(int j=i;j<arr.length;j++) {

				int sum = 0;

				if(i==0)
					sum = prefixSum[j];
				else
					sum = prefixSum[j] - prefixSum[i-1];
				
				System.out.println(sum);
			}
		}
	}
}
