
import java.util.List;

public interface BookingInterface {
  Booking bookSeat(Customer customer, Show show, List<Integer> seatIds);

  void cancelBooking(int bookingId);
}
