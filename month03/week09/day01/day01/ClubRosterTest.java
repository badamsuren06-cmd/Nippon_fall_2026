

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class ClubRosterTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class ClubRosterTest
{
  @Test
  public void testAddNumbersCapacity(){
      ClubRoster clubRoster = new ClubRoster();
      
      clubRoster.addMember("Nomin");
      
      clubRoster.addMember("Bold");
      
      assertEquals(2, clubRoster.getMemberCount());
      
      assertTrue(clubRoster.removeMember("Nomin"));
      
      assertFalse(clubRoster.removeMember("Unknown"));
      
      assertEquals(1, clubRoster.getMemberCount());

      
  }
}
