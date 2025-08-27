// Double Recursion

class DoubleRecursion {

	void fun(int num) {

		if(num<=1)
			return;

		fun(num-2);

		System.out.println(num);

		fun(num-1);
	}

	public static void main(String args[]) {

		int num = 5;

		DoubleRecursion obj = new DoubleRecursion();

		obj.fun(num);

	}
}
