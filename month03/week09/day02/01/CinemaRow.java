
/**
 * Write a description of class CinemaRow here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CinemaRow
{
    private boolean[] seats;

    public CinemaRow(int totalSeats){
        if (totalSeats > 0){
            totalSeats = 0;
        }else{
            totalSeats = 10;
        }
    }

    public boolean bookSeat(int seatIndex){
        if( 0 <= seatIndex < seats.length && !seats[seatIndex]){
            seats[seatIndex] = true;
            return true;
        }
        return false;
    }

    public int countFreeSeats(){
        int freecount = 0;

        for (boolean seat : seats) {
            if (!seats){
                count++;
            }
        }
        return count++;

    }
    
    public boolean hasTwoAdjacentFreeSeats(){
        
    }
    
}

