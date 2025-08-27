/* 2'd matrix
 
   Given an 2'd array.
   Iterate through entire matrix column by column.

   Arr = {{1,2,3,4},{5,6,7,8},{9,10,11,12}}

   Output = 1  5  9
            2  6 10
	    3  7 11
	    4  8 12                  */

import java.util.*;
class ArrayDemo {

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number of rows:");
		int row = sc.nextInt();
		
		System.out.println("Enter number of columns:");
		int col = sc.nextInt();

		int arr[][] = new int[row][col];
		
		System.out.println("Enter array elements:");
		for(int i=0;i<row;i++) {

			for(int j=0;j<col;j++) {

				arr[i][j] = sc.nextInt();
			}
		}

		for(int i=0;i<arr[0].length;i++) {

			for(int j=0;j<arr.length;j++) {

				System.out.print(arr[j][i]+" ");
			}

			System.out.println();
		}
  	}	
}
