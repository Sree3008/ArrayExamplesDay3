import java.util.*;
public class Insert_an_element_At_Given_index {
	class Main{
		public static void main(String[] args) {
			Scanner ob=new Scanner(System.in);
			int[] arr=new int[10];
			int index=5;
			int element=90;
			int[] arr1=new int[6];
			for(int i=0;i<index;i++) {
				arr1[i]=arr[i];
			}
			arr[index]=element;
			for(int i=element+1;i<arr.length;i++) {
				arr1[i]=arr[i];
			}
			for(int i:arr1) {
				System.out.println(i);
			}
			
		}
	}
}
