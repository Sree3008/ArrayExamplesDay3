import java.util.*;
public class specificNumber {
	public static void main(String[] args) {
		int[] arr= {1,2,3,2,3};
		int spef_num_count=2;
		int c=0;
		for(int i:arr) {
			if(i==spef_num_count) {
				c++;
			}
		}
		System.out.print("Specific number count "+spef_num_count+" is "+c);
	}
}
