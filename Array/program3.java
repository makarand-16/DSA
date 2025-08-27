/* Return the count of pairs (i,j) with Arr[i] + Arr[j] = K
     Arr = [3,5,2,1,-3,7,8,15,6,13]
     N = 10
     k = 10 

     Note = i != j
     O/p = 6         */


import java.util.*;

class ArrayDemo {

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Array Size:");
		int N = sc.nextInt();

		System.out.println("Enter addition of (i,j) you want to return:");
		int K = sc.nextInt();

		int arr[] = new int[N];

		System.out.println("Enter Array Elements:");

		for(int i=0;i<N;i++) {

			arr[i]=sc.nextInt();
		}

		int count = 0;

		for(int i=0;i<N;i++) {

			for(int j =0;j<N;j++) {

				if(arr[i]+arr[j]==K && i!=j) {
					count++;
				}
			}
		}

		System.out.println("Count "+count);
	}
}



	
