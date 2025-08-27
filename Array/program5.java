
// Second Max Element


class ArrayDemo {

	public static void main(String args[]) {

		int arr[] = new int[]{1,2,3,4,5,7,12,11};
		int N = 8;

		for(int i =0;i<arr.length;i++) {

			for(int j=0;j<arr.length;j++) {

				if(arr[i]<arr[j]) {
					int x = arr[i];
					arr[i] = arr[j];
					arr[j] = x;

				}
			}
		}

		for(int i =0;i<arr.length;i++) {

			System.out.println(arr[i]);
		}

		System.out.println("Second Max Element "+arr[N-2]);
	}
}
