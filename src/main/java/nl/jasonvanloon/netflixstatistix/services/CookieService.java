package nl.jasonvanloon.netflixstatistix.services;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public final class CookieService {

    public static void removeCookie(HttpServletRequest request, HttpServletResponse response, String id) {
        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            // Check all the cookies
            for (Cookie cookie : cookies) {
                if (!cookie.getName().equals(id)) continue; // Only go further if you have the correct cookie bij id

                // Create a new cookie on the same name with the age 0
                // The browser will automatically invalidate them
                Cookie newCookie = new Cookie(id, "");
                newCookie.setPath("/");
                newCookie.setHttpOnly(true);
                newCookie.setMaxAge(0);

                response.addCookie(newCookie);
            }
        }
    }
}
