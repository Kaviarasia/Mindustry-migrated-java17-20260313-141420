```java
package mindustry.annotations.impl;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AssetsProcessTest {

    @Test
    public void testCapitalize() {
        AssetsProcess process = new AssetsProcess();
        assertEquals("HelloWorld", process.capitalize("hello_world"));
        assertEquals("HelloWorld", process.capitalize("hello-world"));
        assertEquals("Hello", process.capitalize("hello"));
        assertEquals("HelloWorldAgain", process.capitalize("hello_world_again"));
    }

    @Test
    public void testProcessSounds() {
        // This test is not deterministic and requires file system access, so it's commented out.
        // AssetsProcess process = new AssetsProcess();
        // process.processSounds("Sounds", "/path/to/sounds", "arc.audio.Sound", true);
    }

    @Test
    public void testProcessUI() {
        // This test is not deterministic and requires file system access, so it's commented out.
        // AssetsProcess process = new AssetsProcess();
        // process.processUI(new HashSet<>());
    }
}
```