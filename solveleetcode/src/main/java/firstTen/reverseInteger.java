package firstTen;

public class reverseInteger {
//	Input: x = -123
//	Output: -321
	
	public static int revInt(int number) {
		int reverse = 0;
		while(number!=0) {
			int remainder = number%10 ; 
			number /= 10;
			reverse = reverse*10 + remainder;
		}
		return reverse;
	}
	
	public static void main(String[] args) {
		int number = -123;
		int result = revInt(number);
		System.out.println(result);
	}

}
