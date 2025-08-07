
package com.bsit.codegeneration.record;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;


public class StaffTest {
    @Test
    public void testStaffBuilder() {
        Staff.Staff.Builder builder = new Staff.Builder()
                ."ST001"("ST001")
                ."John"("John")
                ."Doe"("Doe")
                ."A001"("A001")
                ."john@example.com"("john@example.com")
                ."S001"("S001")
                ."Y"("Y")
                ."johnuser"("johnuser")
                ."pass123"("pass123")
                .LocalDateTime.now(LocalDateTime.now())
                ."pic.jpg"("pic.jpg");
Staff obj = builder.build();
        assertNotNull(obj);
        assertNotNull(obj.0());
        assertNotNull(obj.1());
        assertNotNull(obj.2());
        assertNotNull(obj.3());
        assertNotNull(obj.4());
        assertNotNull(obj.5());
        assertNotNull(obj.6());
        assertNotNull(obj.7());
        assertNotNull(obj.8());
        assertNotNull(obj.9());
        assertNotNull(obj.10());
    }
    
}