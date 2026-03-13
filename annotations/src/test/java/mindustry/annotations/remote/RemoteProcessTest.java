```java
package mindustry.annotations.remote;

import mindustry.annotations.Annotations.Remote;
import mindustry.annotations.Annotations.TypeIOHandler;
import mindustry.annotations.util.TypeIOResolver;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RemoteProcessTest {

    @Test
    public void testProcess() {
        // Create a new instance of RemoteProcess
        RemoteProcess remoteProcess = new RemoteProcess();

        // Test process method
        try {
            remoteProcess.process(null);
        } catch (Exception e) {
            fail("Exception occurred during process method call");
        }
    }

    @Test
    public void testSupportedAnnotationTypes() {
        // Get the supported annotation types
        String[] supportedAnnotationTypes = RemoteProcess.class.getAnnotation(SupportedAnnotationTypes.class).value();

        // Check if the supported annotation types match the expected types
        assertEquals(2, supportedAnnotationTypes.length);
        assertTrue(java.util.Arrays.asList(supportedAnnotationTypes).contains("mindustry.annotations.Annotations.Remote"));
        assertTrue(java.util.Arrays.asList(supportedAnnotationTypes).contains("mindustry.annotations.Annotations.TypeIOHandler"));
    }

    @Test
    public void testCallLocation() {
        // Check if the callLocation is "Call"
        assertEquals("Call", RemoteProcess.callLocation);
    }
}
```