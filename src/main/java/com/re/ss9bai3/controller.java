package com.re.ss9bai3;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class controller {
    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String theme, HttpServletResponse response) {
        Cookie themeCookie = new Cookie("site_theme", theme);

        themeCookie.setMaxAge(30 * 24 * 60 * 60);

        themeCookie.setHttpOnly(true);

        themeCookie.setPath("/");

        response.addCookie(themeCookie);

        return "redirect:/";
    }

    @GetMapping("/")
    public String homePage(
            @CookieValue(value = "site_theme", defaultValue = "light") String currentTheme,
            Model model) {

        model.addAttribute("theme", currentTheme);

        return "index";
    }
}
