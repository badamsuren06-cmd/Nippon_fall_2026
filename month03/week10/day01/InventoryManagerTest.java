

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class InventoryManagerTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class InventoryManagerTest
{
    @Test
    public void testRestockAccumulatesQuantity(){
        InventoryManager inv = new InventoryManager();
        inv.restockItem("Дэвтэр", 10);
        inv.restockItem("Дэвтэр", 5);
        assertEquals(15, inv.checkStock("Дэвтэр"));
        assertEquals(0, inv.checkStock("Байхгүй бараа"));
        
    }
    
    @Test
    public void testSellItemSuccess(){
        InventoryManager inv = new InventoryManager();
        inv.restockItem("Pen", 20);
        assertTrue(inv.sellItem("Pen", 7));
        assertEquals(13, inv.checkStock("Pen"));
    }
}
