/* Print the subarray which has a largest sum.
 
   Arr = [-2,1,-3,4,-1,2,1,-5,4]
   
   Output = [4 -1 2 1]   => This subarray has a largest sum = 6.    */


import java.util.*;
class ArrayDemo {

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Array Size");
		int arr_size = sc.nextInt();
		
		int arr[] = new int[arr_size];

		System.out.println("Enter Array elements");
		for(int i=0;i<arr.length;i++) {

			arr[i] = sc.nextInt();
		}

		int sum = 0;
		int maxSum = Integer.MIN_VALUE;

		int x = -1;
		int startIndex = -1;
		int endIndex = -1;

		for(int i=0;i<arr.length;i++) {

			if(sum == 0)
				x = i;
			
			sum = sum + arr[i];

			if(sum > maxSum) {
	
				maxSum = sum;
				startIndex = x;
				endIndex = i;
			}

			if(sum<0)
				sum = 0;
		}

		for(int i=startIndex;i<=endIndex;i++) {

			System.out.print(arr[i]+" ");
		}

		System.out.println();
	}
}
