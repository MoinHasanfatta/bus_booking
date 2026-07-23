package afternoon;

import java.io.FileWriter;
import java.io.IOException;

public class WriteAFile {

	public static void main(String[] args) throws IOException {
		FileWriter ww = new FileWriter("C:\\Users\\Moin\\OneDrive\\Desktop\\hello.txt");
		ww.write("Welcome to coding in Java");
		ww.write("\n Java is actually not very hard");
		System.out.println("Job done");
		ww.close();

	}

}
