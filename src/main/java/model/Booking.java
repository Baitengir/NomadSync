package model;

public class Booking {
    private Long id;
    private String guestName;
    private String location;
    private String dateFrom;
    private String dateTo;
    private int guestCount;
    private int amountKgs;
    private Long hostChatId;
    private BookingStatus status;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getGuestName() { return guestName; }
    public void setGuestName(String guestName) { this.guestName = guestName; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDateFrom() { return dateFrom; }
    public void setDateFrom(String dateFrom) { this.dateFrom = dateFrom; }

    public String getDateTo() { return dateTo; }
    public void setDateTo(String dateTo) { this.dateTo = dateTo; }

    public int getGuestCount() { return guestCount; }
    public void setGuestCount(int guestCount) { this.guestCount = guestCount; }

    public int getAmountKgs() { return amountKgs; }
    public void setAmountKgs(int amountKgs) { this.amountKgs = amountKgs; }

    public Long getHostChatId() { return hostChatId; }
    public void setHostChatId(Long hostChatId) { this.hostChatId = hostChatId; }

    public BookingStatus getStatus() { return status; }
    public void setStatus(BookingStatus status) { this.status = status; }
}
