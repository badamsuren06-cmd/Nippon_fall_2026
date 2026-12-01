

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class CinemaRowTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class CinemaRowTest
{
    @Test
 public void testBookingAndFreeCount() {
 CinemaRow row = new CinemaRow(5);
 assertEquals(5, row.countFreeSeats());
 assertTrue(row.bookSeat(2));
 assertFalse(row.bookSeat(2)); // Давхар захиалах боломжгүй
 assertEquals(4, row.countFreeSeats());
 }
 @Test
 public void testAdjacentFreeSeats() {
 // TODO: 4 суудалтай эгнээнд 0-р суудлыг захиалахад зэрэгцээ сул
суудал байгаа (true),
 // харин нэмээд 2-р суудлыг захиалахад зэрэгцээ сул суудал байхгүй (false) болохыг шалгана уу
 }
 @Test
 public void testInvalidSeatIndex() {
 // TODO: -1 болон хэмжээнээс хэтэрсэн индекс дээр bookSeat() false буцаахыг шалгана уу
 }
}
