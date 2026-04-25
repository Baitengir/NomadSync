package bot;

import config.AppConfig;
import handler.CommandHandler;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.AnswerCallbackQuery;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import repository.BookingRepository;
import service.BookingService;
import service.NotificationService;

import java.io.Serializable;

public class BookingBot extends TelegramLongPollingBot {

    private final CommandHandler commandHandler;
    private final CallbackHandler callbackHandler;

    public BookingBot() {
        BookingRepository repository = new BookingRepository();
        BookingService bookingService = new BookingService(repository);
        NotificationService notificationService = new NotificationService(this);
        this.commandHandler = new CommandHandler(bookingService, notificationService, this);
        this.callbackHandler = new CallbackHandler(bookingService, this);
    }

    @Override
    public String getBotUsername() {
        return AppConfig.getBotUsername();
    }

    @Override
    public String getBotToken() {
        return AppConfig.getBotToken();
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            commandHandler.handle(update.getMessage());
        } else if (update.hasCallbackQuery()) {
            callbackHandler.handle(update.getCallbackQuery());
        }
    }

    public <T extends Serializable, M extends BotApiMethod<T>> void executeSafe(M method) {
        try {
            execute(method);
        } catch (TelegramApiException e) {
            System.err.println("[Bot] Failed to execute method: " + e.getMessage());
        }
    }

    public void answerCallback(String callbackId) {
        AnswerCallbackQuery answer = AnswerCallbackQuery.builder()
                .callbackQueryId(callbackId)
                .build();
        executeSafe(answer);
    }
}
