package com.hexaware.booking;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BookingServiceTest {
    @Mock BookingService.BookingDao dao;
    @Mock BookingService.PaymentGateway gateway;
    @InjectMocks BookingService service;
    @Captor ArgumentCaptor<String> seatCaptor;

    @Test
    void testBookSeatSuccess() {
        when(dao.isSeatAvailable("AI-202", "1A")).thenReturn(true);
        when(gateway.charge("Arun", 5000.0)).thenReturn(true);

        String res = service.bookSeat("AI-202", "1A", "Arun", 5000.0);
        assertEquals("CONFIRMED:AI-202:1A", res);

        verify(dao, times(1)).saveBooking(eq("AI-202"), seatCaptor.capture(), eq("Arun"));
        assertEquals("1A", seatCaptor.getValue());
    }

    @Test
    void testPaymentFailureDoesNotSaveBooking() {
        when(dao.isSeatAvailable("AI-202", "1A")).thenReturn(true);
        when(gateway.charge("Arun", 5000.0)).thenReturn(false);

        assertThrows(RuntimeException.class, () -> service.bookSeat("AI-202", "1A", "Arun", 5000.0));
        verify(dao, never()).saveBooking(any(), any(), any());
    }

    @Test
    void testOptionalFindBooking() {
        when(dao.findBooking("PNR-1")).thenReturn(Optional.of("CONFIRMED"));
        assertEquals("CONFIRMED", service.getBookingStatus("PNR-1").orElse("NONE"));
    }
}
