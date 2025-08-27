
// Reverse the array without using extra space 

// *Optimized Approach Approach* Without Using Extra Space


/* class ArrayDemo {

	 public static void main(String args[]) {

		 int arr[] = new int[]{1,2,3,4,5,6,7,8,9,10,11};
		 int N = 11;
		 int j = N-1;

		 for(int i=0;i<j;i++) {

			 int x = arr[i];
			 arr[i] = arr[j];
			 arr[j] = x;
			 j--;
		}

		for(int i=0;i<arr.length;i++) {

			System.out.println(arr[i]);
		}
	}
}*/

// *Group force Approach* Using Extra Space


class ArrayDemo {

	public static void main(String args[]) {

		int arr[] = new int[]{1,2,3,4,5};

		int N = 5;

		int arr1[] = new int[N];

		for(int i =0;i<arr.length;i++) {

			arr1[i]=arr[N-1];
			N--;
		}

		for(int i=0;i<arr1.length;i++) {

			System.out.println(arr1[i]);
		}
	}
}


