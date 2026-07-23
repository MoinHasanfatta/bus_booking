package afternoon;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadAFile {

	public static void main(String[] args) throws FileNotFoundException {
		File ff = new File("C:\\Users\\Moin\\OneDrive\\Desktop\\CS2.txt");
		Scanner ss = new Scanner(ff); // copy constructor + checked exception
		while(ss.hasNext()) {
		System.out.println(ss.nextLine());
		}
		ss.close();
	}

}
