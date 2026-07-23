package afternoon;

public class SomeCode {

	public static void main(String[] args) {
		System.out.println("Good Afternoon");
		String [] fruits = {"apple","mango","banana","grapes"};
		String city = null;
		try {
			System.out.println(fruits[5]);
			int c = 30/0;
			System.out.println(city.length());
		}catch(Exception e) {
			System.out.println(e.getMessage());
		} finally {
			System.out.println("Always run but use carefully");
		}
		
		System.out.println("This is very important line print it always");

	}

}
