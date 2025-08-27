

// Equilibrium Index:

import java.util.*;
class ArrayDemo {

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter array size:");
		int arr_size = sc.nextInt();

		int arr[] = new int[arr_size];

		System.out.println("Enter array elements:");
		for(int i=0;i<arr_size;i++) {

			arr[i] = sc.nextInt();
		}

		int flag = 0;

		for(int i=0;i<arr.length;i++) {

			int leftsum = 0;
			int rightsum = 0;

			for(int j=0;j<i;j++) {

				leftsum = leftsum + arr[j];
			}

			for(int j=i+1;j<arr.length;j++) {

				rightsum = rightsum + arr[j];
			}

			if(leftsum == rightsum) {
				System.out.println("index: "+i);
			        flag = 1;
				break;
			}
		}

		if(flag==0)
			System.out.println("-1");
	}
}
