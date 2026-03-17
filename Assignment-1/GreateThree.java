import java.util.*;
class GreateThree{
	public static void main(String[] args){
	int[] arr = {4,6,2,8,9,5,1};
	Arrays.sort(arr);
	for(int i=arr.length-1; i>arr.length-4; i--){
		System.out.println(arr[i]);
	}	
}
}