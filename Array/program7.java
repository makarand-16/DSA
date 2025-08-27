

/* Build an array rightmax of size N.
   Rightmax of i contain the maximum for the index i to the index N-1.

Arr : [-3,6,2,4,5,2,8,-9,3,1]
N = 10
RightMax : [8,8,8,8,8,8,8,3,3,1]  */


// Optimized approach

import java.util.*;
class ArrayDemo {

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter array size");
		int size = sc.nextInt();

		int arr[] = new int[size];

		System.out.println("Enter array elements");
		for(int i=0;i<size;i++) {

			arr[i] = sc.nextInt();
		}

		int rightMax[] = new int[size];

		rightMax[size-1] = arr[size-1];

		for(int i= size-2;i>=0;i--) {
			
			if(rightMax[i+1]<arr[i])
				rightMax[i]=arr[i];
		  	else
				rightMax[i]=rightMax[i+1];
		}

		for(int i=0;i<size;i++) {

			System.out.println(rightMax[i]);
		}
	}
}






