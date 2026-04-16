import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.Test;

public class CharacterFrequencyCounterTest {
    @Test
    void testCharacterShowUpMutipleTimesGivesCorrectFrequency() {
        // Arrange
        CharacterFrequencyCounter counter = new CharacterFrequencyCounter("hello");
      
        // Act
        int actual = counter.getFrequency('l');
        // Assert
        assertEquals(2, actual);
    }
    @Test
    void TestGetRelativeFrequencyReturn0ForMissingCharacter() {
        // Arange
        CharacterFrequencyCounter counter = new CharacterFrequencyCounter("hello");
        // Act
        double actual = counter.getRelativePercentage('x');
        // Assert
        assertEquals(0.0 ,actual, .0001);
    }
}