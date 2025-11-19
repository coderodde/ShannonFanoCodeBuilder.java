package io.github.coderodde.encoding;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public final class CodeWordTest {
    
    @Test
    public void prependBit() {
        final CodeWord cw = new CodeWord(3);
        cw.set(1);
        cw.set(2);
        cw.prependBit(false);
        assertEquals("0110", cw.toString());
        
        cw.prependBit(true);
        assertEquals("10110", cw.toString());
    }

    @Test
    public void getSetUnset() {
        final CodeWord cw = new CodeWord(4);
        
        assertFalse(cw.get(0));
        cw.set(0);
        assertTrue(cw.get(0));
        cw.unset(0);
        assertFalse(cw.get(0));
        
        
        assertFalse(cw.get(1));
        cw.set(1);
        assertTrue(cw.get(1));
        cw.unset(1);
        assertFalse(cw.get(1));
        
        
        assertFalse(cw.get(2));
        cw.set(2);
        assertTrue(cw.get(2));
        cw.unset(2);
        assertFalse(cw.get(2));
        
        
        assertFalse(cw.get(2));
        cw.set(2);
        assertTrue(cw.get(2));
        cw.unset(2);
        assertFalse(cw.get(2));
        
    }
}
