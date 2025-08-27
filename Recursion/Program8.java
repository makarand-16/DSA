// Double Recursion

class DoubleRecursion {

	int fun(int num) {

		if(num<=1)
			return 1;

		return fun(num-2) + fun(num-1);
	}

	public static void main(String args[]) {

		int num = 5;

		DoubleRecursion obj = new DoubleRecursion();

		int ret = obj.fun(num);

		System.out.println(ret);
	}
}
