package com.nomadsync.notification.adapter;

import com.nomadsync.booking.domain.Booking;
import com.nomadsync.host.domain.Host;
import com.nomadsync.notification.port.NotificationPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class TelegramNotificationAdapter implements NotificationPort {
    @Override
    public void sendBookingRequest(Booking booking, Host host) {
        // Simulate sending a Telegram message/webhook
        log.info("[Telegram] Sending booking request to host {} (chatId={}): bookingId={}, inventoryId={}, dates={}..{}", 
                host.getName(), host.getTelegramChatId(), booking.getId(), booking.getInventoryId(), booking.getStartDate(), booking.getEndDate());
    }
}
