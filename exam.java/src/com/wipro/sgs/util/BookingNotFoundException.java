package com.wipro.sgs.util;

public class BookingNotFoundException extends Exception{
		public String toString() {
			System.out.println("Booking not found");
			return null;
			
		}
	}
