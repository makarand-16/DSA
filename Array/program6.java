

/* Given an integer array of size N.
   Build an array leftmax of size N.
   leftmax of i contins the maximum for the index 0 to the index i

     Arr : [-3,6,2,4,5,2,8,-9,3,1]
     N = 10
     leftMax : [-3,6,6,6,6,6,8,8,8,8]  */


// Group force Approach

/*import java.util.*;
class ArrayDemo {

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Array Size");
		int size = sc.nextInt();

		int arr[] = new int[size];

		System.out.println("Enter Array Elements");
		for(int i = 0;i<size;i++) {

			arr[i] = sc.nextInt();
		}

		int leftMax[] = new int[size];

		for(int i=0;i<size;i++) {

			int maxEle = Integer.MIN_VALUE;

			for(int j=0;j<=i;j++) {

				if(arr[j]>maxEle)
					maxEle = arr[j];
			}

			leftMax[i] = maxEle;
		}

		for(int i=0;i<size;i++) {

		       System.out.println(leftMax[i]);
		}
	}
}*/






// Optimized Approach


import java.util.*;
class ArrayDemo {

	public static void main(String[] args) {

        	Scanner sc = new Scanner(System.in);

	        System.out.println("Enter array size");
         	int size = sc.nextInt();

		int arr[] = new int[size];

        	System.out.println("Enter array element");
        	for(int i=0;i<size;i++) {

	        	arr[i] = sc.nextInt();
        	}

        	int leftMax[] = new int[size];

        	leftMax[0] = arr[0];

		for(int i=1;i<size;i++) {

			if(arr[i]>leftMax[i-1])
				leftMax[i] = arr[i];
			else
				leftMax[i] = leftMax[i-1];
		}

		for(int i=0;i<size;i++) {

			System.out.println(leftMax[i]);
		}
	}
}


