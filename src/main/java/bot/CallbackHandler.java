package bot;

import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageText;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import service.BookingService;

public class CallbackHandler {

    private final BookingService bookingService;
    private final BookingBot bot;

    public CallbackHandler(BookingService bookingService, BookingBot bot) {
        this.bookingService = bookingService;
        this.bot = bot;
    }

    public void handle(CallbackQuery callbackQuery) {
        String data = callbackQuery.getData();
        String callbackId = callbackQuery.getId();
        long chatId = callbackQuery.getMessage().getChatId();
        int messageId = callbackQuery.getMessage().getMessageId();

        if (data == null || !data.contains(":")) {
            bot.answerCallback(callbackId);
            return;
        }

        String[] parts = data.split(":", 2);
        String action = parts[0];
        long bookingId;
        try {
            bookingId = Long.parseLong(parts[1]);
        } catch (NumberFormatException e) {
            bot.answerCallback(callbackId);
            return;
        }

        String resultText;
        if ("CONFIRM".equals(action)) {
            bookingService.confirm(bookingId);
            resultText = "✅ Бронь #" + bookingId + " подтверждена!";
        } else if ("REJECT".equals(action)) {
            bookingService.reject(bookingId);
            resultText = "❌ Бронь #" + bookingId + " отклонена.";
        } else {
            bot.answerCallback(callbackId);
            return;
        }

        EditMessageText editMessage = EditMessageText.builder()
                .chatId(String.valueOf(chatId))
                .messageId(messageId)
                .text(resultText)
                .build();

        bot.executeSafe(editMessage);
        bot.answerCallback(callbackId);
    }
}
