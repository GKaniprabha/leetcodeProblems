package firstTen;

public class Palindrome {
	public static boolean isPalindrome(int number) {
		int result = 0;
		if(number<0) {
			return false;
		}
		while(number != 0) {
			int remainder = number%10;
			number /= 10;
			result = result*10 + remainder;
		}
		if(result == number) {
			return true;
		}
		
		return false;
	}
	public static void main(String[] args) {
		int number = 121;
		boolean result = isPalindrome(number);
		System.out.println(result);
	}

}
