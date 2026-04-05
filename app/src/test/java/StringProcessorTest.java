import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StringProcessorTest {

    StringProcessor processor = new StringProcessor();

    @Test
    @DisplayName("Check if Capitalized input becomes Exact Lowercase")
    void testExactLowerCharacter() {
        String input = "Alperen"; 
        
        String result = processor.convertToExactLower(input);
        
        assertEquals("alperen", result, "Input must be converted to EXACT lower characters!");
        
        assertNotEquals('A', result.charAt(0));
    }

    @Test
    @DisplayName("Check Mixed Case Input")
    void testMixedCase() {
        String input = "JaVaTeSt";
        
        assertEquals("javatest", processor.convertToExactLower(input));
    }
}