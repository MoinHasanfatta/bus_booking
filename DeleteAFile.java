package afternoon;

import java.io.File;

public class DeleteAFile {
	
	public static void main(String[] args) {
		File ff = new File("C:\\Users\\Moin\\OneDrive\\Desktop\\hello.txt");
		if(ff.delete()) {
			System.out.println(ff.getName() + " deleted successfully");
		} else {
			System.out.println(ff.getName() + " file not found");
		}
	}

}
