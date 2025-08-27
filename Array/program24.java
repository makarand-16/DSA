/* 2'd Matrix
 
   Given an 2'd array.
   Interate through entire mtrix row by row.    

   Arr = {{1,2,3,4},{5,6,7,8},{9,10,11,12}}

   Output = 1  2  3  4
            5  6  7  8
	    9 10 11 12             */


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
		for(int i =0;i<row;i++) {

			for(int j=0;j<col;j++) {

				arr[i][j] = sc.nextInt();
			}
		}

		for(int i =0;i<row;i++) {

			for(int j=0;j<col;j++) {

				System.out.print(arr[i][j]);
			}
	
			System.out.println();
		}
	}
}
