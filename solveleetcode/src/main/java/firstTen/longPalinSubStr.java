package firstTen;

public class longPalinSubStr {
//	Input: s = "babad"
//	Output: "bab"
	
	public static boolean isPalindrome(String subStr) {
		int left=0; int right = subStr.length() - 1;
		while(left<right) {
			if(subStr.charAt(left) != subStr.charAt(right)) {
				return false;
			}
			left++;
			right--;
		}
		return true;
	}
	public static String palSubStr(String s) {
		String longest = "";
		for(int i=0; i<s.length(); i++) {
			for(int j=i+1; j<s.length(); j++) {
				String subStr = s.substring(i,j);
				
				if(isPalindrome(subStr) && subStr.length()>longest.length()) {
					longest = subStr;
				}
			}
		}
		return longest;
	}
	
	public static void main(String[] args) {
		String s = "babad";
		String result = palSubStr(s);
		System.out.println(result);
		System.out.println(result.length());
		
	}

}
