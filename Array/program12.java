                                               // Equilibrium index



// Group force Approach:

import java.util.*;
class ArrayDemo {

	public static void main(String args[]) {

		
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter array size");
		int size = sc.nextInt();

		int arr[] = new int[size];

		System.out.println("Enter array elements");
		for(int i=0;i<arr.length;i++) {
			
			arr[i] = sc.nextInt();
		}

		int flag = 0;

		for(int i=0;i<arr.length;i++) {

			int leftSum = 0;
			int rightSum = 0;

			for(int j=0;j<i;j++) {

				leftSum = leftSum + arr[j];
			}

			for(int j =i+1;j<arr.length;j++) {
	
				rightSum = rightSum + arr[j];
			}

			if(rightSum == leftSum) {

				flag = 1;
				System.out.println("Index: "+i);
				break;
			}	
		}

		if(flag==0)
			System.out.println("-1");
	}
}






