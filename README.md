# NomadSync Booking Bot

Telegram bot for tour booking notifications. Hosts receive booking requests with Confirm/Reject buttons directly in Telegram.

## Setup

### 1. Create PostgreSQL database

```sql
CREATE DATABASE bookingbot;
```

Then apply the schema:

```bash
psql -d bookingbot -f src/main/resources/db/migration/V1__init.sql
```

### 2. Configure bot.properties

Edit `src/main/resources/bot.properties`:

```properties
bot.token=YOUR_BOT_TOKEN
bot.username=YOUR_BOT_USERNAME
host.chat.id=YOUR_TELEGRAM_CHAT_ID
db.url=jdbc:postgresql://localhost:5432/bookingbot
db.username=YOUR_DB_USER
db.password=YOUR_DB_PASSWORD
```

**Getting bot.token and bot.username:**  
Talk to [@BotFather](https://t.me/BotFather) → `/newbot` → follow the steps.

**Getting your chat ID (host.chat.id):**  
Start your bot, send it any message, then open:
```
https://api.telegram.org/bot<YOUR_TOKEN>/getUpdates
```
Look for `"chat":{"id": ...}` in the response.

### 3. Build and run

```bash
mvn compile exec:java -Dexec.mainClass="Main"
```

## Commands

| Command | Description |
|---|---|
| `/start` | Welcome message |
| `/testbooking` | Creates a hardcoded test booking, saves to DB, and sends notification to the host |

## How it works

1. `/testbooking` creates a `PENDING` booking and sends it to the host's Telegram chat.
2. The host sees the booking details with **✅ Подтвердить** and **❌ Отклонить** buttons.
3. Pressing a button updates the booking status in the DB and edits the message to show the result.

## Project structure

```
src/main/java/
├── Main.java                        — entry point
├── bot/
│   ├── BookingBot.java              — TelegramLongPollingBot, executeSafe, answerCallback
│   └── CallbackHandler.java         — processes CONFIRM/REJECT button presses
├── handler/
│   └── CommandHandler.java          — /start, /testbooking
├── model/
│   ├── Booking.java
│   └── BookingStatus.java           — PENDING, CONFIRMED, REJECTED
├── service/
│   ├── BookingService.java          — save, confirm, reject
│   └── NotificationService.java     — sends booking message with inline keyboard
├── repository/
│   └── BookingRepository.java       — plain JDBC: save, findById, updateStatus
└── config/
    └── AppConfig.java               — loads bot.properties, provides getConnection()

src/main/resources/
├── bot.properties                   — tokens, DB credentials
└── db/migration/V1__init.sql        — bookings table DDL
```
