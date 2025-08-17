package firstTen;

import java.util.Arrays;

public class AddTwoNum {
//	Input: l1 = [2,4,3], l2 = [5,6,4]
//	Output: [7,0,8]
	public static int[] addTwoNum(int[] l1, int[] l2) {
		int num1 = convertArrayToNum(l1);
		int num2 = convertArrayToNum(l2);
		int result = num1+num2;
		return convertNumToArr(result);
	}
	public static int convertArrayToNum(int[] arr) {
		int num=0, place=1;
		for(int digit: arr) {
			num = num+ digit*place;
			place *= 10;
		}
		System.out.println(num);
		return num;
	}
	public static int[] convertNumToArr(int num) {
		String str = Integer.toString(num);
		int[] result = new int[str.length()];
		for(int i=0; i<str.length(); i++) {
			result[i] = str.charAt(str.length() -1 - i) - '0';
		}
		return result;
	}
	public static void main(String[] args) {
		int[] l1 = {2,4,3};
		int[] l2 = {5,6,4};
		int[] result = addTwoNum(l1, l2);
		System.out.println(Arrays.toString(result));
	}

}
