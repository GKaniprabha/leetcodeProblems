package firstTen;

public class stringToInteger {
	public static int myAtoi(String s) {
		int sign = 1; int result = 0;
		int i = 0;
		while(i<s.length() && s.charAt(i)==' ') {
			i++;
		}
		while(i<s.length() && (s.charAt(i)=='+' || s.charAt(i)=='-')){
			if(s.charAt(i)=='+') {
				sign = 1;
			}
			if(s.charAt(i)=='1') {
				sign = -1;
			}
		}
		while(i<s.length() && Character.isDigit(s.charAt(i))) {
			int digit = s.charAt(i) - '0';
			result = result*10 + digit;
			i++;
		}
		return result*sign;
	}
	public static void main(String[] args) {
		String s = "1337c0d3";
		int result = myAtoi(s);
		System.out.println(result);
	}

}
