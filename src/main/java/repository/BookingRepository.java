package repository;

import config.AppConfig;
import model.Booking;
import model.BookingStatus;

import java.sql.*;
import java.util.Optional;

public class BookingRepository {

    public Booking save(Booking booking) {
        String sql = "INSERT INTO bookings (guest_name, location, date_from, date_to, guest_count, amount_kgs, host_chat_id, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?) RETURNING id";
        try (Connection conn = AppConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, booking.getGuestName());
            stmt.setString(2, booking.getLocation());
            stmt.setString(3, booking.getDateFrom());
            stmt.setString(4, booking.getDateTo());
            stmt.setInt(5, booking.getGuestCount());
            stmt.setInt(6, booking.getAmountKgs());
            stmt.setLong(7, booking.getHostChatId());
            stmt.setString(8, booking.getStatus().name());
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                booking.setId(rs.getLong("id"));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to save booking", e);
        }
        return booking;
    }

    public Optional<Booking> findById(long id) {
        String sql = "SELECT * FROM bookings WHERE id = ?";
        try (Connection conn = AppConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return Optional.of(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find booking", e);
        }
        return Optional.empty();
    }

    public void updateStatus(long id, BookingStatus status) {
        String sql = "UPDATE bookings SET status = ? WHERE id = ?";
        try (Connection conn = AppConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status.name());
            stmt.setLong(2, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update booking status", e);
        }
    }

    private Booking mapRow(ResultSet rs) throws SQLException {
        Booking b = new Booking();
        b.setId(rs.getLong("id"));
        b.setGuestName(rs.getString("guest_name"));
        b.setLocation(rs.getString("location"));
        b.setDateFrom(rs.getString("date_from"));
        b.setDateTo(rs.getString("date_to"));
        b.setGuestCount(rs.getInt("guest_count"));
        b.setAmountKgs(rs.getInt("amount_kgs"));
        b.setHostChatId(rs.getLong("host_chat_id"));
        b.setStatus(BookingStatus.valueOf(rs.getString("status")));
        return b;
    }
}
