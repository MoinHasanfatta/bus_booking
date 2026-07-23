package afternoon;

import java.util.Arrays;

public class ArrayDemo {

	public static void main(String[] args) {
		// Traditional
		int [] marks = new int [6];
		marks[0] = 56;
		marks[1] = 78;
		marks[2] = 99;
		marks[3] = 74;
		marks[4] = 92;
		marks[5] = 66;
		Arrays.sort(marks);
		for(int i=0;i<marks.length;i++) {
			System.out.print(marks[i]+ " ");			
		}
		System.out.println("\n__________");
		// Modern
		int [] runs = {45,78,42,69,44};
//		for(int i=0;i<runs.length;i++) {
//			System.out.println(runs[i]);
//		}
		// Enhanced for loop
		for(int m : runs) {
			System.out.println(m);
		}
		

	}

}
