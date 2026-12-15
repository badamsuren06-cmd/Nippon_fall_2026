
/**
 * Write a description of class CakeCusttomer here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CakeCustomer extends Customer
{

    public CakeCustomer(String customerName){
        super(customerName);
    }

    @Override
    public int getServiceMinutes() {
        return 4;
    }
}
