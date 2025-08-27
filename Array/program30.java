
/* Given an matrix of size N*M.
   Print all the diagonals (R -> L).

   Note :- row = 0th row

   Arr = {{0,1,2,3,4,5,6},{7,8,9,10,11,12},{13,14,15,16,17,18},{19,20,21,22,23,24},{25,26,27,28,29,30}}
   
   Output = 6 11 16 21 26
  	    5 10 15 20 25
	    4  9 14 19
	    3  8 13
	    2  7
	    1                    */ 
 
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

		for(int j=col-1;j>=0;j--) {

			int i=0;
			int y=j;

			while(i<row && y>=0) {

				System.out.print(arr[i][y]+"  ");
				i++;
				y--;
			}

			System.out.println();
		}
	}
}
