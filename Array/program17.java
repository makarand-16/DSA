/* Given an array of size N.
   print all the subarray.

   int arr[] = {2,4,1,3}  */

import java.util.*;
class ArrayDemo {

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter array size");
		int arr_size = sc.nextInt();

		int arr[] = new int[arr_size];

		System.out.println("enter array elements");
		for(int i=0;i<arr.length;i++) {

			arr[i] = sc.nextInt();
		}

		for(int i=0;i<arr.length;i++) {

			for(int j=i;j<arr.length;j++) {

                         	for(int k=i;k<=j;k++) {

					System.out.print(arr[k]+" ");
				}

				System.out.println();
			}
		}
	}
}
