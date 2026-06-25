import java.util.*;
public class removeDuplicates {
	public static void main(String[] args) {
		int[] arr= {1,2,3,2,3,4};
		ArrayList<Integer> l1=new ArrayList<>();
		for(int i:arr) {
			if(!l1.contains(i)) {
				l1.add(i);
			}
		}
		for(int i:l1) {
			System.out.println(i);
		}
	}
}
