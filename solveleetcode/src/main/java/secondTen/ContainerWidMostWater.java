package secondTen;

public class ContainerWidMostWater {
	public static int AreaOfWater(int[] height) {
		int left = 0;
		int right = height.length - 1;
		int MaxArea = 0;
		while(left<right) {
			int width = right - left;
			int minheight = Math.min(height[left], height[right]);
			int area = width * minheight;
			MaxArea = Math.max(MaxArea, area);
			
			if(height[left] < height[right]) {
				left++ ;
			}else {
				right--;
			}
		}
		return MaxArea;
	}
	public static void main(String[] args) {
		int[] height = {1,8,6,2,5,4,8,3,7};
		int result = AreaOfWater(height);
		System.out.println(result);
	}

}
