/* 2'd matrix.
   
   Given an Square matrix.Print the left diagonal.

	Arr = {{1,2,3},{4,5,6},{7,8,9}}

	Output = 1
		 5
		 9       */


/*class ArrayDemo {

	public static void main(String args[]) {

		int arr[][] = new int[][]{{1,2,3},{4,5,6},{7,8,9}};

		for(int i=0;i<arr.length;i++) {

			System.out.println(arr[i][i]);
		}
	}	
}*/
   
/*Given an Square matrix.Print the right diagonal.

	Arr = {{1,2,3},{4,5,6},{7,8,9}}

	Output = 3
		 5
		 7       */

class ArrayDemo1 {

	public static void main(String args[]) {

		int arr[][] = new int[][]{{1,2,3},{4,5,6},{7,8,9}};

		int i = 0;
		int j = arr.length-1;

		while(i<arr.length && j>=0) {

			System.out.println(arr[i][j]);
			i++;
			j--;
		}
	}	
}
