package bus_reservation;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Booking {

	private String passengerName;
	private int busNumber;
	private LocalDate travelDate;

	public Booking(String passengerName, int busNumber, LocalDate travelDate) {
		this.passengerName = passengerName;
		this.busNumber = busNumber;
		this.travelDate = travelDate;
	}

	public String getPassengerName() {
		return passengerName;
	}

	public void setPassengerName(String passengerName) {
		this.passengerName = passengerName;
	}

	public int getBusNumber() {
		return busNumber;
	}

	public void setBusNumber(int busNumber) {
		this.busNumber = busNumber;
	}

	public LocalDate getTravelDate() {
		return travelDate;
	}

	public void setTravelDate(LocalDate travelDate) {
		this.travelDate = travelDate;
	}

	public Booking() {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter passenger name: ");
		passengerName = sc.nextLine();

		System.out.println("Enter bus number: ");
		busNumber = sc.nextInt();

		System.out.println("Enter travel date in format yyyy-mm-dd : ");
		String dateInput = sc.next();

		try {
			travelDate = LocalDate.parse(dateInput);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public boolean isAvailable(ArrayList<Booking> bookings, ArrayList<Bus> buses) {
		int capacity = 0;

		for (Bus bus : buses) {
			if (bus.getBusNumber() == busNumber) {
				capacity = bus.getCapacity();
			}
		}

		int booked = 0;
		for (Booking booking : bookings) {
			if (booking.busNumber == busNumber && booking.travelDate.equals(travelDate)) {
				booked++;
			}
		}

		return booked < capacity ? true : false;
	}

}
