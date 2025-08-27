

/* Find the shortest subarray containing both min and max elements.
 
	Arr : [1,2,3,1,3,4,6,4,6,3]
        Output: 4	=> smallest sub array length   */


import java.util.*;
class ArrayDemo {

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Array Size:");
		int arr_size = sc.nextInt();

		int arr[] = new int[arr_size];

		System.out.println("Enter Array Elements:");
		for(int i=0;i<arr.length;i++) {
	
			arr[i] = sc.nextInt();
		}

		int minLenght = Integer.MAX_VALUE;

		int minValue = Integer.MAX_VALUE;
		int maxValue = Integer.MIN_VALUE;

		for(int i=0;i<arr.length;i++) {

			if(arr[i]<minValue)
				minValue = arr[i];

			if(arr[i]>maxValue)
				maxValue = arr[i];
		}

		int len = 0;

		for(int i=0;i<arr.length;i++) {

			if(arr[i]==minValue) {

				for(int j=i+1;j<arr.length;j++) {

					if(arr[j]==maxValue) {
						len = j-i+1;
						if(minLenght>len)
							minLenght=len;
					}
				}
		
			}else if(arr[i]==maxValue) {


				for(int j=i+1;j<arr.length;j++) {

					if(arr[j]==minValue) {
						len = j-i+1;
						if(minLenght>len)
							minLenght=len;
					}
				}
			}
		}

		System.out.println("Minlenght: "+minLenght);
	}
}


