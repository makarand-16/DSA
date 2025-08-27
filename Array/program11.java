
/*Given a sorted array of distinct integers and a target value,return the index if the target is found. If not, return the index where it would be if   it were inserted in order.
  You must write an algorithm O(log n) runtime complexity.

	Examples:

		Input : [1,3,5,6] , target = 5
                Output : 2

		Input : [1,3,5,6] , taget = 2
		Output : 1

		Input : [1,3,5,6] , target = 7
		Output : 4                               */
		                 
// Group Force Approach:

import java.util.*;
class ArrayDemo {

	static int retIndex(int arr[],int target) {

		int ret = 0;

		for(int i =0;i<arr.length;i++) {

			if(arr[i]==target) 
				return i;
		}

		for(int i =0;i<arr.length;i++) {

			if(arr[i]>target && target<arr[i])
				return i;
		}

		return arr.length;
	}

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter array size:");
		int size = sc.nextInt();

		int arr[] = new int[size];

		System.out.println("Enter array elements:");
		System.out.println("Array must be sorted:");
		for(int i=0;i<arr.length;i++) {
  			
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Enter target:");
		int target = sc.nextInt();

		System.out.println("index= "+retIndex(arr,target));
	}
}
