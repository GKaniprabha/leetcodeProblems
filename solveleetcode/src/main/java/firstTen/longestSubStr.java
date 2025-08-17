package firstTen;

import java.util.HashSet;

public class longestSubStr {
//	Input: s = "abcabcbb"
//	Output: 3
	public static int lonSubStr(String s) {
		int maxlen = 0, start=0;
		HashSet<Character> StrSet = new HashSet<Character>();
		for(int i=0; i<s.length(); i++) {
			while(StrSet.contains(s.charAt(i))) {
				StrSet.remove(s.charAt(i));
				start++;
			}
			StrSet.add(s.charAt(i));
			maxlen = i - start + 1;
		}
		return maxlen;
	}
	public static void main(String[] args) {
		String s = "abcabcbb";
		int result = lonSubStr(s);
		System.out.println("Longest sub string: "+result);
	}

}
