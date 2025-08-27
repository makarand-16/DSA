
/* Given an square matrix of size N*M.
   Rotate the matrix 90 degree clockwise from the top right corner.

   Note:(No new matrix).

   Example:                                					   
  		  1  2  3  4  5             21 16 11  6  1 
   		  6  7  8  9 10             22 17 12  7  2
		 11 12 13 14 15       =>    23 18 13  8  3
		 16 17 18 19 20             24 19 14  9  4
		 21 22 23 24 25             25 20 15 10  5           */


import java.util.*;
class ArrayDemo {

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number of rows:");
		int row = sc.nextInt();
	
		System.out.println("Enter number of rows:");
		int col = sc.nextInt();

		int arr[][] = new int[row][col];

		System.out.println("Enter array elements:");
		for(int i=0;i<row;i++) {

			for(int j=0;j<col;j++) {

				arr[i][j] = sc.nextInt();
			}
		}

		// 1.Convert into Transpose matrix
		for(int i=0;i<row;i++) {

			for(int j=i+1;j<col;j++) {

				int temp = arr[i][j];
				arr[i][j] = arr[j][i];
				arr[j][i] = temp; 
			}
		 }

		// 2.Reverse
		for(int i=0;i<arr.length;i++) {

			int start = 0;
			int end = arr.length-1;

			while(start<end) {

				int temp = arr[i][start];
				arr[i][start] = arr[i][end];
				arr[i][end] = temp;

				start++;
				end--;
			}
		}

		// 3.Print
		for(int i=0;i<arr.length;i++) {

			for(int j=0;j<arr.length;j++) {

				System.out.print(arr[i][j]+"  ");
			}
			System.out.println();
		}
	}
}
