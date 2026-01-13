package bus_reservation;

public class Bus {

	private int busNumber;
	private boolean isAC;
	private int capacity;

	public Bus(int busNumber, boolean isAC, int capacity) {
		this.busNumber = busNumber;
		this.isAC = isAC;
		this.capacity = capacity;
	}

	public int getBusNumber() {
		return busNumber;
	}

	public void setBusNumber(int busNumber) {
		this.busNumber = busNumber;
	}

	public boolean isAC() {
		return isAC;
	}

	public void setAC(boolean isAC) {
		this.isAC = isAC;
	}

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	public void displayBusInfo() {
		System.out.println("Bus No: " + busNumber + " AC: " + isAC + " Total Capacity: " + capacity);
	}
}
