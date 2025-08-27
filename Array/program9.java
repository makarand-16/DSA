

/* Given a signed 32-bit integer x,return x with its digit reverse.if reversing x causes the value to go outside the signed 32-bit integer
   renge[ -231,231-1],then return 0.
   Assume that environment not allow you to store 64-bit integers ( signed or unsigned ).

   Example:

	Input: x = 123
        Output = 321

 	Input: x = -123
	Output = -321

	Input: x = 120
        Output: = 21           */


import java.util.*;
class RevNumDemo {
	
	static int revNumber(int num) {

		int rev = 0;

		while(num!=0) {

			if(-231 <= num && num <= 231-1) {

				int rem = num%10;
			        rev = rev*10 + rem;
				num = num/10;
			
			}else{
				return 0;
			}
		}

		return rev;

	}	

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter no between -231 to 230");

		int num = sc.nextInt();

		System.out.println(revNumber(num));
	}
}



