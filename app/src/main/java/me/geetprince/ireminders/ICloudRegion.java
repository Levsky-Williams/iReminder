package me.geetprince.ireminders;

import java.net.URI;
import java.util.Locale;

/** iCloud service regions and strict host validation for WebView navigation. */
enum ICloudRegion {
    MAINLAND("https://www.icloud.com.cn/reminders"),
    INTERNATIONAL("https://www.icloud.com/reminders");

    private final String remindersUrl;

    ICloudRegion(String remindersUrl) { this.remindersUrl = remindersUrl; }
    String remindersUrl() { return remindersUrl; }

    static ICloudRegion fromStored(String value) {
        return "international".equals(value) ? INTERNATIONAL : MAINLAND;
    }

    static boolean isAllowedHost(String host) {
        if (host == null) return false;
        String h = host.toLowerCase(Locale.US);
        return h.equals("icloud.com") || h.endsWith(".icloud.com")
                || h.equals("icloud.com.cn") || h.endsWith(".icloud.com.cn")
                || h.equals("apple.com") || h.endsWith(".apple.com")
                || h.equals("apple-cloudkit.com") || h.endsWith(".apple-cloudkit.com");
    }

    static boolean isAllowedUrl(String value) {
        try {
            URI uri = URI.create(value);
            return "https".equalsIgnoreCase(uri.getScheme()) && isAllowedHost(uri.getHost());
        } catch (Exception ignored) { return false; }
    }
}
