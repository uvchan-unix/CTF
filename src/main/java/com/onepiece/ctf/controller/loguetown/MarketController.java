package com.onepiece.ctf.controller.loguetown;

import com.onepiece.ctf.service.loguetown.MarketService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/loguetown/api/market")
public class MarketController {

    private final MarketService marketService;

    public MarketController(MarketService marketService) {
        this.marketService = marketService;
    }

    @PostMapping("/chest")
    public ResponseEntity<?> unlockChest(@RequestBody Map<String, String> payload,
                                         HttpServletResponse response) {
        String password = payload.get("password");

        if ("4980".equals(password)) {
            // Set a cookie
            Cookie cookie = new Cookie("chestUnlocked", "true");
            cookie.setPath("/");
            cookie.setHttpOnly(true);
            cookie.setMaxAge(60 * 60);
            response.addCookie(cookie);

            String filePath = "/assets/loguetown/chest/chest.zip";
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "filePath", filePath
            ));
        } else {
            return ResponseEntity.status(401).body(Map.of(
                    "success", false,
                    "message", "Wrong password"
            ));
        }
    }


}
