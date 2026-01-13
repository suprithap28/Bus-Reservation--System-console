package bus_reservation;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		ArrayList<Bus> buses = new ArrayList<>();

		buses.add(new Bus(1, true, 2));
		buses.add(new Bus(2, false, 50));
		buses.add(new Bus(3, true, 48));

		ArrayList<Booking> bookings = new ArrayList<>();

		int userOption = 1;
		Scanner sc = new Scanner(System.in);

		System.out.println("Available Buses: ");
		for (Bus bus : buses) {
			bus.displayBusInfo();
		}

		System.out.println();

		while (userOption == 1) {
			System.out.println("Enter 1 to Book & any other number to Exit");
			userOption = sc.nextInt();
			System.out.println();

			if (userOption == 1) {
				System.out.println("Booking ...");
				Booking booking = new Booking();

				if (booking.isAvailable(bookings, buses)) {

					bookings.add(booking);

					System.out.println("Your booking is confirmed.");
					System.out.println("------------------------------------------");
					System.out.println("Your Booking Details:");
					System.out.println("Travel Date: " + booking.getTravelDate());
					System.out.println("Passenger Name: " + booking.getPassengerName());
					System.out.println("Bus Number: " + booking.getBusNumber());
					System.out.println("------------------------------------------");

				} else {
					System.out.println("Sorry, the bus is full. Try another bus or date.");

				}

			} else {
				System.out.println("System is exiting ...");
			}
		}
	}

}
