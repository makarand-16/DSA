
/* Given an square matrix of size N*M.
   Convert the matrix to its Transpose matrix.

   Example:                                 1  6 11 16 21					   
  		  1  2  3  4  5             2  7 12 17 22  
   		  6  7  8  9 10             3  8 13 18 23
		 11 12 13 14 15       =>    4  9 14 19 24
		 16 17 18 19 20             5 10 15 20 25
		 21 22 23 24 25                               */


import java.util.*;
class ArrayDemo {

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number of rows:");
		int row = sc.nextInt();
	
		System.out.println("Enter number of rows:");
		int col = sc.nextInt();

		int arr[][] = new int[row][col];

		for(int i=0;i<row;i++) {

			for(int j=0;j<col;j++) {

				arr[i][j] = sc.nextInt();
			}
		}

		for(int i=0;i<row;i++) {

			for(int j=i+1;j<col;j++) {

				int temp = arr[i][j];
				arr[i][j] = arr[j][i];
				arr[j][i] = temp; 
			}
		 }

		for(int i=0;i<row;i++) {

			for(int j=0;j<col;j++) {

				System.out.print(arr[i][j]+"  ");
			}
			System.out.println();
		}



	}
}
