```java
package mindustry.annotations.impl;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StructProcessTest {

    @Test
    public void testVarSize() {
        // Test boolean
        assertEquals(1, StructProcess.typeSize(TypeKind.BOOLEAN));

        // Test byte
        assertEquals(8, StructProcess.typeSize(TypeKind.BYTE));

        // Test short
        assertEquals(16, StructProcess.typeSize(TypeKind.SHORT));

        // Test float
        assertEquals(32, StructProcess.typeSize(TypeKind.FLOAT));

        // Test char
        assertEquals(32, StructProcess.typeSize(TypeKind.CHAR));

        // Test int
        assertEquals(32, StructProcess.typeSize(TypeKind.INT));

        // Test invalid type
        assertThrows(IllegalArgumentException.class, () -> StructProcess.typeSize(TypeKind.DOUBLE));
    }

    @Test
    public void testTypeForSize() {
        // Test byte
        assertEquals(byte.class, StructProcess.typeForSize(8));

        // Test short
        assertEquals(short.class, StructProcess.typeForSize(16));

        // Test int
        assertEquals(int.class, StructProcess.typeForSize(32));

        // Test long
        assertEquals(long.class, StructProcess.typeForSize(64));

        // Test invalid size
        assertThrows(IllegalArgumentException.class, () -> StructProcess.typeForSize(65));
    }

    @Test
    public void testBitString() {
        // Test bit string with offset and size
        assertEquals("0b10000000L", StructProcess.bitString(7, 8, 8));

        // Test bit string with size
        assertEquals("0b11110000L", StructProcess.bitString(4, 8));
    }
}
```