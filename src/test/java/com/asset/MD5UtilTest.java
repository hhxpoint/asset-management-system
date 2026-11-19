package com.asset;

import com.asset.util.MD5Util;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class MD5UtilTest {
    @Test
    public void adminPasswordHash() {
        assertEquals("0192023a7bbd73250516f069df18b500", MD5Util.md5("admin123"));
    }

    @Test
    public void verifyPassword() {
        String hash = MD5Util.md5("admin123");
        assertTrue(hash.equals(MD5Util.md5("admin123")));
    }
}

