
/* Given an N*N matrix.
   Print the boundary in clockwise fashion.

   Example:   1  2  3  4  5
   	      6  7  8  9 10
   	     11 12 13 14 15
	     16 17 18 19 20
	     21 22 23 24 25

   Output : 1,2,3,4,5,10,15,20,25,24,23,22,21,16,11,6             */

   	     
import java.util.*;
class ArrayDemo {
	
	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number of rows:");
		int row = sc.nextInt();
		
		System.out.println("Enter number of columns:");
		int col = sc.nextInt();

		int arr[][] = new int[row][col];

		System.out.println("Enter array elemnts:");
		for(int i=0;i<row;i++) {

			for(int j=0;j<col;j++) {

				arr[i][j] = sc.nextInt();
		 	}
		}

		int i = 0;
		int j = 0;
		int N = arr.length;

		while(N > 1) {
			
			for(int x =0;x<arr.length-1;x++) {

				System.out.print(arr[i][j]+"  ");
				j++;
			}

			for(int x =0;x<arr.length-1;x++) {

				System.out.print(arr[i][j]+"  ");
				i++;
			}

			for(int x =0;x<arr.length-1;x++) {

				System.out.print(arr[i][j]+"  ");
				j--;
			}

			for(int x =0;x<arr.length-1;x++) {
	
				System.out.print(arr[i][j]+"  ");
				i--;
			}

			N = N-2;
			i++;
			j++;
		}

		if(N==1)
			System.out.print(arr[i][j]);
	}
}
