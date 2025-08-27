
// Count the no of elements having atlest 1 element greater than itself

// *Group Force Approach*

/*class ArrayDemo {

	public static void main(String args[]) {

		int arr[] = new int[]{2,5,1,4,8,0,8,1,3,8};
		int N = 10;
		int count = 0;

		for(int i=0;i<arr.length;i++) {

			for(int j=0;j<arr.length;j++) {

				if(arr[i]<arr[j]) {

					count++;
					break;
				}
			}
		}

		System.out.println("Count: "+count);
	}
}*/

// *Optimized Approach*

class ArrayDemo {

	public static void main(String args[]) {

		int arr[] = new int[]{2,5,1,4,8,0,8,1,3,8};
		int N =10;
		int count = 0;

		//Find Max Number
		int maxEle = Integer.MIN_VALUE;

		for(int i=0;i<N;i++) {

			if(arr[i] > maxEle)
				maxEle = arr[i];
		}                                                       // Max Number is 8

		//Count of How many times Max Numer is Occured
		for(int i=0;i<N;i++) {

			if(arr[i]==maxEle)
				count++;
		}                                                       // Toatal count of max number(8) is 3

		// Total elements in Array - Count of Max Number
		System.out.println(N-count);                            // 10-3 = 7   
	}
}
