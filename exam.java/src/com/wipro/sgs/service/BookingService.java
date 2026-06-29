package com.wipro.sgs.service;
import java.util.*;
import com.wipro.sgs.*;
import com.wipro.sgs.entity.*;
import com.wipro.sgs.util.*;
public class BookingService {
    private ArrayList<User> users;
    private ArrayList<Ground> grounds;
    private ArrayList<Booking> bookings;

    public BookingService(ArrayList<User> users,
                          ArrayList<Ground> grounds,
                          ArrayList<Booking> bookings) {
        this.users = users;
        this.grounds = grounds;
        this.bookings = bookings;
    }

    // Validate User
    public boolean validateUser(String userId)
            throws InvalidUserException {

        for (User user : users) {
            if (user.getUserId().equals(userId))
                return true;
        }

        throw new InvalidUserException();
    }

    // Find Ground
    public Ground findGround(String groundId)
            throws GroundNotFoundException {

        for (Ground ground : grounds) {
            if (ground.getGroundId().equals(groundId))
                return ground;
        }

        throw new GroundNotFoundException();
    }

    // Check Slot Availability
    public boolean checkSlotAvailability(String groundId,
                                         String date,
                                         String timeSlot)
            throws GroundUnavailableException {

        for (Booking booking : bookings) {

            if (booking.getGroundId().equals(groundId)
                    && booking.getDate().equals(date)
                    && booking.getTimeSlot().equals(timeSlot)) {

                throw new GroundUnavailableException();
            }
        }

        return true;
    }

    // Book Ground
    public Booking bookGround(String userId,
                              String groundId,
                              String date,
                              String timeSlot)
            throws Exception {

        validateUser(userId);

        Ground ground = findGround(groundId);

        checkSlotAvailability(groundId, date, timeSlot);

        double fare = calculateFare(ground, timeSlot);

        String bookingId = "B" +
                UUID.randomUUID().toString().substring(0, 6);

        Booking booking = new Booking(bookingId,userId,groundId,date,timeSlot,fare);

        booking.setBookingId(bookingId);
        booking.setUserId(userId);
        booking.setGroundId(groundId);
        booking.setDate(date);
        booking.setTimeSlot(timeSlot);
        booking.setTotalFare(fare);

        bookings.add(booking);

        return booking;
    }

    // Calculate Fare
    public double calculateFare(Ground ground,
                                String timeSlot)
            throws BookingOperationException {

        try {

            String[] parts = timeSlot.split("-");

            int start = Integer.parseInt(
                    parts[0].trim().split(" ")[0]);

            int end = Integer.parseInt(
                    parts[1].trim().split(" ")[0]);

            if (parts[0].contains("PM") && start != 12)
                start += 12;

            if (parts[1].contains("PM") && end != 12)
                end += 12;

            int hours = end - start;

            if (hours <= 0)
                throw new BookingOperationException();

            return hours * ground.getHourlyRate();

        } catch (Exception e) {
            throw new BookingOperationException();
        }
    }

    // Cancel Booking
    public void cancelBooking(String bookingId)
            throws BookingNotFoundException {

        Iterator<Booking> iterator = bookings.iterator();

        while (iterator.hasNext()) {

            Booking booking = iterator.next();

            if (booking.getBookingId().equals(bookingId)) {

                iterator.remove();
                return;
            }
        }

        throw new BookingNotFoundException();
    }

    // Print User Bookings
    public void printUserBookings(String userId) {

        for (Booking booking : bookings) {

            if (booking.getUserId().equals(userId)) {

                Ground ground = null;

                try {
                    ground = findGround(booking.getGroundId());

                    System.out.println("Booking ID : " +
                            booking.getBookingId());

                    System.out.println("Ground     : " +
                            ground.getGroundName());

                    System.out.println("Date       : " +
                            booking.getDate());

                    System.out.println("Time Slot  : " +
                            booking.getTimeSlot());

                    System.out.println("Fare       : " +
                            booking.getTotalFare());

                    System.out.println("--------------------------");

                } catch (Exception e) {
                }
            }
        }
    }

    // Print Ground Schedule
    public void printGroundSchedule(String groundId,
                                    String date) {

        System.out.println("Schedule for Ground : " + groundId);

        for (Booking booking : bookings) {

            if (booking.getGroundId().equals(groundId)
                    && booking.getDate().equals(date)) {

                System.out.println(
                        booking.getTimeSlot() +
                        " -> User : " +
                        booking.getUserId());
            }
        }
    }
}