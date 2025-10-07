package helloworld;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class helloworldTest {

    @Test
    void testGetMessage() {
        // ✅ Must exactly match the method name above
        String result = helloworld1.getMessage();
        assertEquals("Hello, World from Eclipse!", result);
    }
}
