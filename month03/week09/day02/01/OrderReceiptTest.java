

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class OrderReceiptTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class OrderReceiptTest
{
   @Test
   public void testCategoryTotalUsesEquals(){
       OrderReceipt receipt = new OrderReceipt();
       receipt.addItem(new OrderItem("Apple", "frut", 3500.0));
       receipt.addItem(new OrderItem("Bred", "food", 2200.0));
       receipt.addItem(new OrderItem("Banana", "frutt", 4500.0));
       
       assertEquals(8000.0, receipt.getCategoryTotal(new String("frut")), 0.001);
       assertEquals(0.0, receipt.getCategoryTotal("Drink"), 0.001);
   }
}
