/* Given an array of size N.
  print the sum of every single subarray.   */

import java.util.*;
class ArrayDemo {

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter array size");
		int arr_size = sc.nextInt();

		int arr[] = new int[arr_size];

		System.out.println("Enter array elements");
		for(int i=0;i<arr.length;i++) {

			arr[i] = sc.nextInt();
		}

		System.out.println("================================");

		for(int i=0;i<arr.length;i++) {

			for(int j=i;j<arr.length;j++) {

				int sum = 0;

				for(int k=i;k<=j;k++) {

					sum = sum + arr[k];
				}

				System.out.println(sum);
			}
		}
	}
}
