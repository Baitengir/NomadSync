package handler;

import bot.BookingBot;
import model.Booking;
import model.BookingStatus;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;
import service.BookingService;
import service.NotificationService;

public class CommandHandler {

    private final BookingService bookingService;
    private final NotificationService notificationService;
    private final BookingBot bot;

    public CommandHandler(BookingService bookingService, NotificationService notificationService, BookingBot bot) {
        this.bookingService = bookingService;
        this.notificationService = notificationService;
        this.bot = bot;
    }

    public void handle(Message message) {
        String text = message.getText();
        long chatId = message.getChatId();

        if ("/start".equals(text)) {
            handleStart(chatId);
        } else if ("/testbooking".equals(text)) {
            handleTestBooking(chatId);
        }
    }

    private void handleStart(long chatId) {
        SendMessage msg = SendMessage.builder()
                .chatId(String.valueOf(chatId))
                .text("👋 Добро пожаловать в NomadSync!\n\nИспользуйте /testbooking для тестирования системы уведомлений.")
                .build();
        bot.executeSafe(msg);
    }

    private void handleTestBooking(long chatId) {
        Booking booking = new Booking();
        booking.setGuestName("Айгуль");
        booking.setLocation("Сон-Куль");
        booking.setDateFrom("15 июля 2026");
        booking.setDateTo("20 июля 2026");
        booking.setGuestCount(4);
        booking.setAmountKgs(25000);
        booking.setHostChatId(chatId);
        booking.setStatus(BookingStatus.PENDING);

        Booking saved = bookingService.save(booking);
        notificationService.sendBookingToHost(saved);
    }
}
