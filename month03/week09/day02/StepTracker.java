import java.util.ArrayList;
/**
 * Write a description of class StepTracker here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class StepTracker
{
    private int[] dailySteps;
    public StepTracker(){
        dailySteps = new int[7];
    }
    
    // recordSteps 
    // Input; int dayIndex, int steps
    // output: boolean
    
    // тухайн одорт нь хэдэн алхам алхасныг хадгал
    // анхаарах зүйл index нь 0 болон 6 - аас хэтэрч болохгүй
    // 
    
    public boolean recordSteps(int dayIndex, int steps){
        if (dayIndex >= 0 && dayIndex < dailySteps.length && steps > 0){
            dailySteps[dayIndex] = steps;
            return true;
        }
        return false;
    }
    
    //getTotalSteps 
    //input: null
    // output: int 
    // for loop ашиглаад өдрүүдийн нийт алхамыг бодож үр дүнг буцаадаг байна
    
    public int getTotalSteps(){
        int sum = 0;
        for (int i = 0; i < dailySteps.length; i++){
            sum = sum + dailySteps[i];
        }
        return sum;
    }
}
