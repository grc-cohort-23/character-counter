import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Assert;
import org.junit.jupiter.api.Test;

public class CharacterFrequencyCounterTest {
    @Test
    void testCharacterShowsUpMultipleTimesGivesCorrectFrequency(){
        
        // Arrange
        CharacterFrequencyCounter counter = new CharacterFrequencyCounter("AAAAAA");

        // Act
        int val = counter.getFrequency('a');

        // Assert
        assertEquals(6, val);
    }
    
    @Test
    void testgetreletivefrequencyreturns0formissingcharacter(){
         
        // Arrange
        CharacterFrequencyCounter counter = new CharacterFrequencyCounter("AAAAAA");

        // Act
        double val = counter.getFrequency('x');

        // Assert
        assertEquals(0.0, val, 0.0001);
        
    }
    @Test
    void lowerCaseTest (){
        CharacterFrequencyCounter counter = new CharacterFrequencyCounter("AAAAAA");
        assertTrue(counter.getFrequency('A') == 6 );
    }    
}