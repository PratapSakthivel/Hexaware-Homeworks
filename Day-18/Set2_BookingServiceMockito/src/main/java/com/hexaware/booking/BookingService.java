package com.hexaware.booking;

import java.util.Optional;

public class BookingService {
    public interface BookingDao {
        boolean isSeatAvailable(String flightId, String seatNo);
        void saveBooking(String flightId, String seatNo, String passenger);
        Optional<String> findBooking(String pnr);
    }

    public interface PaymentGateway {
        boolean charge(String passenger, double amount);
    }

    private final BookingDao dao;
    private final PaymentGateway gateway;

    public BookingService(BookingDao dao, PaymentGateway gateway) {
        this.dao = dao;
        this.gateway = gateway;
    }

    public String bookSeat(String flightId, String seatNo, String passenger, double amount) {
        if (!dao.isSeatAvailable(flightId, seatNo)) {
            throw new IllegalStateException("Seat already booked");
        }
        if (!gateway.charge(passenger, amount)) {
            throw new RuntimeException("Payment failed");
        }
        dao.saveBooking(flightId, seatNo, passenger);
        return "CONFIRMED:" + flightId + ":" + seatNo;
    }

    public Optional<String> getBookingStatus(String pnr) {
        return dao.findBooking(pnr);
    }
}
