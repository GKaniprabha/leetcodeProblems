package firstTen;

import java.util.Arrays;

public class medianOfSortedArr {
//	Input: nums1 = [1,2], nums2 = [3,4]
//	Output: 2.50000
	
	public static void main(String[] args) {
		int[] nums1 = {1,2};
		int[] nums2 = {3,4};
		int[] mergedArray = new int[nums1.length + nums2.length];
		for(int i=0; i<nums1.length; i++) {
			mergedArray[i] = nums1[i];
		}
		for(int i=0; i<nums2.length; i++) {
			mergedArray[i+nums1.length] = nums2[i];
		}
		Arrays.sort(mergedArray);
		String result = Arrays.toString(mergedArray);
		System.out.println(result);
		
		int arrLen = mergedArray.length;
		if(arrLen%2 == 0) {
			double median = (mergedArray[(mergedArray.length)/2] + mergedArray[(mergedArray.length)/2 - 1])/2.0;
			System.out.println("Median of sorted Array: "+ median);
		}else {
			double median = (mergedArray[(mergedArray.length)/2]);
			System.out.println("Median of sorted Array: "+ median);
		}
	}

}
