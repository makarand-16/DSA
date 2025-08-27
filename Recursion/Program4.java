
import java.util.*;
class Recursion {

	int fun(int num) {

		if(num==0)
			return 1;

		return 5 + fun(--num);

	}

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number");
		int num = sc.nextInt();

		System.out.println("Start main");

		Recursion obj = new Recursion();
		int ret=obj.fun(num);
		System.out.println(ret);

		System.out.println("End main");
	}
}
