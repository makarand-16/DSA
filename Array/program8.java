
/* Given an charactor array (Lowercase).
   Return the count of pair(i,j) such that,

   a) i<j
   b) arr[i] = 'a'
      arr[j] = 'g'

	Arr : [a,b,e,g,a,g]
	output = 3               */

// Group Force Approach

/*class ArrayDemo {

	public static void main(String args[]) {

		char arr[] = new char[]{'a','b','e','g','a','g'};
		int N = 6;

		int count = 0;

		for(int i =0;i<N;i++) {

			for(int j=i+1;j<N;j++) {

					if(arr[i]=='a' && arr[j]=='g') 
						count++;
			}
		}
		System.out.println(count);
	}
}*/

// Optimized code:

import java.util.*;
class CountOfPair {

	static int pairCount(char arr[],char firstEle,char lastEle) {

		int count = 0;
		int pair = 0;

		for(int i =0;i<arr.length;i++) {

			if(arr[i]==firstEle) {
				count++;
			}else if(arr[i]==lastEle) {

				pair = pair + count;
			}
		}

		return pair;
	}

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter array size");
		int size = sc.nextInt();

		char arr[] = new char[size];

		System.out.println("Enter array elements");
		for(int i=0;i<arr.length;i++) {

			arr[i] = sc.next().charAt(0);
		}
		
		System.out.println("Enter the pair name you have to count:");
		char firstEle = sc.next().charAt(0);
		char lastEle  = sc.next().charAt(0);

		System.out.println("Count: " + pairCount(arr,firstEle,lastEle));
	}
}




