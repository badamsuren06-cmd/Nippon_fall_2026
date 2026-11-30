import java.util.ArrayList;
/**
 * Write a description of class Numbers here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Numbers
{
    public ArrayList<Integer> numbers;

    public Numbers(){
        int[] integerNumbers = { 1, 2, 3, 4,};
        
        double[] doubleNumbers = {2.5, 6.5, 7.8};
        
        String[] stringNumbers = {"hello", "hallo", "Sainuu"};
        
        char[] charNumbers = {'A', 'B', 'C'};
        
        numbers = new ArrayList();
    }
    
    public void addNumbers(int number){
        numbers.add(number);
    }
    
    public ArrayList<Integer> getList(){
        return numbers;
    }
    
    public int getMemberCount(){
        return numbers.size();
    }
    
    public void deleteMemberByIndex(int index){
        numbers.remove(index);
    }
}
