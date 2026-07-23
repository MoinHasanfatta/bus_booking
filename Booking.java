package afternoon;

public class Booking {

	public static void main(String[] args) {
		Bus volvo = new Bus(2);
		
		Thread t1 = new Thread(volvo);
		Thread t2 = new Thread(volvo);
		Thread t3 = new Thread(volvo);
		
		t1.start();
		t2.start();
		t3.start();
		
		t1.setName("Moin");
		t2.setName("Disha");
		t3.setName("Alok");

	}

}
