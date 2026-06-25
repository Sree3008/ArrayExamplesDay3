import java.util.*;
public class jumpingStatement {
	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5};
		for(int i:arr) {
			if(i==2) {
				continue;
			}
			System.out.println("Continue "+i);
		}
		for(int i:arr) {
			if(i==2) {
				break;
			}
			System.out.println("break "+i);
		}
		for(int i:arr) {
			if(i==2) {
				return;
			}
			System.out.println("return "+i);
		}
	}
}
