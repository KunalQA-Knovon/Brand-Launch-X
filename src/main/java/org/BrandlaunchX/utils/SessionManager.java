package org.BrandlaunchX.utils;

import lombok.Getter;
import lombok.Setter;
import org.openqa.selenium.Cookie;

import java.util.Set;

public class SessionManager {

    @Getter
    @Setter
    private static Set<Cookie> cookies;

    public static boolean hasSession() {
        return cookies != null && !cookies.isEmpty();
    }
}
