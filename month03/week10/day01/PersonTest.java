

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class PersonTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class PersonTest
{
    @Test
    public void personDescribesItself(){
        Person person = new Person("Bold");
        assertEquals("Хүн: Bold", person.describe());
        
    }
    
    @Test
    public void studentExtendsTheDescription(){
        Student student = new Student("Bold", "icode");
        assertEquals("Хүн: Bold, icode", student.describe());
    }
    
    @Test
    public void studentInheritsName(){
        Student student = new Student("Badamsuren", "icode");
        assertEquals("Хүн: Badamsuren, icode", student.describe());
    }
}
