
// find total sub-array count .

import java.util.*;
class ArrayDemo {

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter array size:");
		int arr_size = sc.nextInt();

		int arr[] = new int[arr_size];
		
		System.out.println("Enter array elements:");
		for(int i=0;i<arr.length;i++) {

			arr[i] = sc.nextInt();
		}

		int count = 0;

		for(int i=0;i<arr.length;i++) {

			for(int j=i;j<arr.length;j++) {

				count++;
			}
		}

		System.out.println("Subarray Count: "+count);
	}
}
