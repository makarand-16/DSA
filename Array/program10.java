
 /*Given an array of integers numbers and an integer target, return indices of the two numbers such that they add up to target.
   You may assume that each input would have exactly one solution,and you may not use the same element twice.
   You can return the answer in any order.

   	Example : 
		
		Input : [2,7,11,15] , target = 9
  		Output : [0,1]

		Input : [3,2,4] , target = 6
                Output : [1,2]

		Input : [3,3] , target = 6
                Output : [0,1]

	Constraints:

		2 <= nums.length <= 104
		-109 <= nums[i] <= 109
		-109 <= target <= 109
		Only one valid answer exist.               */


 // Group Force Approach:

import java.util.*;
class ArrayDemo {

	static int[] toSum(int nums[],int target) {

		int arr[] = new int[2];

		for(int i=0;i<nums.length;i++) {

			for(int j=i+1;j<nums.length;j++) {

				if(nums[i]+nums[j]==target) {

					arr[0] = i;
					arr[1] = j;

					return arr;
				}
			}
		}

		return arr;
	}

	public static void main(String args[]) {

		
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter array Size:");
		
		int size = sc.nextInt();

		int nums[] = new int[size];

		System.out.println("Enter array elements:");
		for(int i=0;i<nums.length;i++) {

			nums[i] = sc.nextInt();
		}

		System.out.println("Enter target:");
		int target = sc.nextInt();

	        int arr[] = toSum(nums,target);
		
		if(arr[0]>=0 && arr[1]>0)
			System.out.println("["+ arr[0]+","+arr[1] +"]");
		else
			System.out.println("Target not found");
	}
}
