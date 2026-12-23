package com.dsa;

public class CointainerWithMostWater11p {

	public static void main(String[] args) {
		
		
		int height[] = {1,8,6,2,5,4,8,3,7};
		
		int l=0;
		int r=height.length-1;
		int max=0;
		
		while(l<r) {
			int h=Math.min(height[l],height[r]);
			
			int w=r-l;
			
			int area=h*w;
			
			max=Math.max(max, area);
			
			if(height[l]<height[r])
				l++;
			else
				r--;
		}
		
		System.out.println(max);

	}

}
