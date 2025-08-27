
/*  Given the score of the last 10 overs of a cricket match(ODI).
    
    Score:    288 312 330 349 360 383 394 406 436 439
    
    Overs:    41  42  43  44  45  46  47  48  49  50

    Calculate How many runs were Scored

    Query:  From __  Over | To __ Over | TotalScore
      
      1.         45            50            79
      2.         49            49            30
      3.         42            45            72         */


                               // PREFIX SUM

// Optimized Code:

import java.util.*;
class ArrayDemo {

	public static void main(String args[]) {

		int arr[] = new int[]{288,312,330,349,360,383,394,406,436,439};
		int N = 10;
		int Q = 3;

		int prefixArr[] = new int[N];

	        prefixArr[0] = arr[0];

		for(int i=1;i<N;i++) {

			prefixArr[i] =  prefixArr[i-1]-arr[i];
		}

		Scanner sc = new Scanner(System.in);

		int totalScore = 0;

		for(int i =0;i<Q;i++) {

			int startOver = sc.nextInt();
			int endOver = sc.nextInt();

			if(startOver == 0)
				totalScore = prefixArr[endOver];
			else
				totalScore = prefixArr[endOver] + prefixArr[startOver-1];

			System.out.println(totalScore);
		}
	}
}



