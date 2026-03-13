```java
package mindustry.annotations.misc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoadRegionProcessorTest {

    @Test
    public void testCount() {
        LoadRegionProcessor processor = new LoadRegionProcessor();
        assertEquals(0, processor.count("test", "[]"));
        assertEquals(1, processor.count("test[]", "[]"));
        assertEquals(2, processor.count("test[][]", "[]"));
    }

    @Test
    public void testParse() {
        LoadRegionProcessor processor = new LoadRegionProcessor();
        assertEquals("\"test\"", processor.parse("test"));
        assertEquals("\" + ((mindustry.world.Block)content).size + \"", processor.parse("@size"));
        assertEquals("\" + content.name + \"", processor.parse("@"));
        assertEquals("\" + INDEX0 + \"", processor.parse("#1"));
        assertEquals("\" + INDEX1 + \"", processor.parse("#2"));
        assertEquals("\" + INDEX0 + \"", processor.parse("#"));
    }
}
```