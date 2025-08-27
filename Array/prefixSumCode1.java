 
/* Given an array of size N and Q numbers of Queries.
   Qurey contain two parameters (s,e).
   ( s = startingIndex and e = endingIndex ) 
   For all queries,print the sum of all elements from index s to index e.

           Arr : [-3,6,2,4,5,2,8,-9,3,1]
	   N = 10
	   Q = 3

   Queries   s-index    e-index   sum

   query1:     1          3       12
   query2:     2          7       12
   query3:     1          1       6       */


/* Group Force Approach:

import java.util.*;
class ArrayDemo {

	public static void main(String args[]) {

		int arr[] = new int[]{-3,6,2,4,5,2,8,-9,3,1};
		int N = 10;
		int Q = 3;

		Scanner sc = new Scanner(System.in);

		for(int i=1;i<=Q;i++) {

			int startIndex = sc.nextInt();
			int endIndex = sc.nextInt();
			int sum = 0;

			for(int j = startIndex;j<=endIndex;j++) {

				sum = sum + arr[j];

			}

			System.out.println("Sum "+sum);
		}
	}
}*/

                                        // PREFIX SUM

// Optimized Code:
 
import java.util.*;
class ArrayDemo {

	public static void main(String args[]) {

		int arr[] = new int[]{-3,6,2,4,5,2,8,-9,3,1};
		int N = 10;
		int Q = 3;

		int prefixArr[] = new int[N];

		prefixArr[0] = arr[0];

		for(int i =1;i<N;i++) {

			prefixArr[i] = prefixArr[i-1] + arr[i];
		}

		Scanner sc = new Scanner(System.in);

		int sum = 0;

		for(int i =0;i<Q;i++) {

			int startIndex = sc.nextInt();
			int endIndex = sc.nextInt();

			if(startIndex == 0) 
				sum =  prefixArr[endIndex];
			else
				sum =  prefixArr[endIndex] - prefixArr[startIndex-1];
			
			System.out.println(sum);
		}
	}
}










		

		
		
