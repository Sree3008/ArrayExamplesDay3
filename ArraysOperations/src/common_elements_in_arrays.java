import java.util.*;
public class common_elements_in_arrays {
	public static void main(String[] args) {
		int[] arr= {1,2,3,3,4,5};
		int[] arr1= {1,2,3,3,4,5,6};
		if(arr.length!=arr1.length) {
			System.out.print("Both have non common elements");
			return;
		}
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=arr1[i]) {
				System.out.print("Both have non common elements");
				return;
			}
		}
		System.out.print("Both have common elements");
	}
}
