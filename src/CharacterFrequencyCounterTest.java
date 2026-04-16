import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.Test;

public class CharacterFrequencyCounterTest {

    @Test
    void testCheracterShowsUpMultipleTimesGivesCorrectFrequency(){
        //arrange
        CharacterFrequencyCounter counter = new CharacterFrequencyCounter("hello");

        //act
        int actual = counter.getFrequency('l');

        //assert
        assertEquals(2, actual);
    }

    @Test
    void testGetRelativeFrequencyReturns0ForMissingCheracter(){
        //Arange
        CharacterFrequencyCounter counter = new CharacterFrequencyCounter("hello");

        //Act
        double actual = counter.getRelativePercentage('x');

        //Assert
        assertEquals(0.0, actual, 0.0001);
    }
    
}