package me.geetprince.ireminders;

import static org.junit.Assert.*;
import org.junit.Test;

public class ICloudRegionTest {
    @Test public void defaultsToMainland() { assertEquals(ICloudRegion.MAINLAND, ICloudRegion.fromStored(null)); }
    @Test public void selectsInternational() { assertEquals(ICloudRegion.INTERNATIONAL, ICloudRegion.fromStored("international")); }
    @Test public void strictHosts() {
        assertTrue(ICloudRegion.isAllowedHost("www.icloud.com.cn"));
        assertTrue(ICloudRegion.isAllowedHost("idmsa.apple.com"));
        assertFalse(ICloudRegion.isAllowedHost("evilicloud.com"));
        assertFalse(ICloudRegion.isAllowedHost("icloud.com.evil.test"));
    }
}
