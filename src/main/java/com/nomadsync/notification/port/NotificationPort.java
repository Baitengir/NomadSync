package com.nomadsync.notification.port;

import com.nomadsync.booking.domain.Booking;
import com.nomadsync.host.domain.Host;

public interface NotificationPort {
    void sendBookingRequest(Booking booking, Host host);
}
