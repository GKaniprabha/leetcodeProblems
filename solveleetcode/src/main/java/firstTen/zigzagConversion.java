package firstTen;

public class zigzagConversion {
	public static String zigzag(String s, int numRows) {
		if(numRows == 0 || s.length()<numRows) {
			return s;
		}
		String[] rowStr = new String[numRows];
		for(int i=0; i<numRows; i++) {
			rowStr[i] = "";
		}
		boolean goingDown = false;
		int row = 0;
		for(int i=0; i<s.length(); i++) {
			rowStr[row] = rowStr[row] + s.charAt(i);
			if(row == 0 || row == numRows - 1) {
				goingDown = !goingDown;
			}
			if(goingDown) {
				row += 1;
			}else {
				row -= 1;
			}
		}
		String result = "";
		for(int i=0; i<numRows; i++) {
			result += rowStr[i];
		}
		
		return result;
	}
	public static void main(String[] args) {
		String s = "PAYPALISHIRING";
		int numRows = 3;
		String result = zigzag(s, numRows);
		System.out.println(result);
	}

}
