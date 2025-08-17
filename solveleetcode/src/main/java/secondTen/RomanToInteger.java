package secondTen;

import java.util.HashMap;
import java.util.Map;

public class RomanToInteger {
	public static int romToInt(String s) {
		Map<Character, Integer> romMap = new HashMap<Character, Integer>();
		romMap.put('I', 1);
		romMap.put('V', 5);
		romMap.put('X', 10);
		romMap.put('L', 50);
		romMap.put('C', 100);
		romMap.put('D', 500);
		romMap.put('M', 1000);
		
		int total = 0;
		for(int i=0; i<s.length(); i++) {
			int currentValue = romMap.get(s.charAt(i));
			if(i+1 <s.length() && currentValue<romMap.get(s.charAt(i+1))) {
				total -= currentValue;
			}else {
				total += currentValue;
			}
		}
		
		return total;
	}
	public static void main(String[] args) {
		System.out.println(romToInt("MCMXCIV"));
	}

}
