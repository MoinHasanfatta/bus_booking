package afternoon;

public class Bus extends Thread {
	int available = 5;
	int passanger;
	Bus(int seat){
		passanger = seat;
	}
	@Override
	public synchronized void run() {
		String name = Thread.currentThread().getName();
		if(available >= passanger) {
			System.out.println("Booking done "+ name);
			available -= passanger;
		} else {
			System.out.println("Sorry booking full "+ name);
		}
	}
}
