package service;

import model.Booking;
import model.BookingStatus;
import repository.BookingRepository;

public class BookingService {

    private final BookingRepository repository;

    public BookingService(BookingRepository repository) {
        this.repository = repository;
    }

    public Booking save(Booking booking) {
        return repository.save(booking);
    }

    public void confirm(long bookingId) {
        repository.updateStatus(bookingId, BookingStatus.CONFIRMED);
    }

    public void reject(long bookingId) {
        repository.updateStatus(bookingId, BookingStatus.REJECTED);
    }
}
