package service;

import bot.BookingBot;
import model.Booking;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

import java.util.List;

public class NotificationService {

    private final BookingBot bot;

    public NotificationService(BookingBot bot) {
        this.bot = bot;
    }

    public void sendBookingToHost(Booking booking) {
        String text = String.format(
                "🔔 Новая бронь!\n" +
                "📍 %s (%s)\n" +
                "📅 %s - %s\n" +
                "👥 %d гостей\n" +
                "💰 %d KGS (после комиссии)",
                booking.getGuestName(),
                booking.getLocation(),
                booking.getDateFrom(),
                booking.getDateTo(),
                booking.getGuestCount(),
                booking.getAmountKgs()
        );

        InlineKeyboardButton confirmBtn = InlineKeyboardButton.builder()
                .text("✅ Подтвердить")
                .callbackData("CONFIRM:" + booking.getId())
                .build();

        InlineKeyboardButton rejectBtn = InlineKeyboardButton.builder()
                .text("❌ Отклонить")
                .callbackData("REJECT:" + booking.getId())
                .build();

        InlineKeyboardMarkup keyboard = InlineKeyboardMarkup.builder()
                .keyboardRow(List.of(confirmBtn, rejectBtn))
                .build();

        SendMessage message = SendMessage.builder()
                .chatId(String.valueOf(booking.getHostChatId()))
                .text(text)
                .replyMarkup(keyboard)
                .build();

        bot.executeSafe(message);
    }
}
