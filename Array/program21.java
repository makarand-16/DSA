/* Given an array if size N.
   Print the total sum of all subarray.  */


import java.util.*;
class ArrayDemo {

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("enter array size");
		int arr_size = sc.nextInt();

		int arr[] = new int[arr_size];

		System.out.println("enter array elements");
		for(int i=0;i<arr.length;i++) {

			arr[i] = sc.nextInt();
		}

		int totalSum = 0;
		
		for(int i=0;i<arr.length;i++) {

			int sum = 0;
			for(int j=i;j<arr.length;j++) {

				sum = sum + arr[j];
				totalSum = totalSum + sum;
			}
		}

		System.out.println(totalSum);
	}
}
