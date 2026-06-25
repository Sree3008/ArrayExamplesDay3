import java.util.*;

public class FindingElements {
	static boolean search(int[] arr,int search) {
		for(int i:arr) {
			if(i==search){
				return true;
			}
		}
		return false;
	}
	static void searchelement(int[] arr,int search) {
		System.out.println("Returing the index position: " + Arrays.binarySearch(arr,search));
	}
	
	static void clone_element(int[] arr) {
		int[] arr3=arr.clone(); 
		System.out.println("Cloning: "+ Arrays.toString(arr3));
	}
	static void copy_Of(int[] arr) {
		int[] arr4=Arrays.copyOf(arr,3);
		System.out.println("CopyOf: "+ Arrays.toString(arr4));
	}
	static void equals_array(int[] arr,int[] arr1) {
		System.out.println("Equals of two array: "+ Arrays.equals(arr,arr1));
	}
	static void compare_array(int[] arr,int[] arr1) {
		System.out.println("Compare Arrays: "+Arrays.compare(arr, arr1));
	}
	public static void main(String[] args) {
		Scanner ob=new Scanner(System.in);
		int[] arr= {1,2,3,4,5};
		int[] arr1= {1,2,3,4,5};
		int search=3;
		boolean res=search(arr,search);
		System.out.println("Returning boolean value to find if it is present or not: "+ res);
		searchelement(arr,search);
		clone_element(arr);
		copy_Of(arr);
		equals_array(arr,arr1);
		compare_array(arr,arr1);
	}
}
