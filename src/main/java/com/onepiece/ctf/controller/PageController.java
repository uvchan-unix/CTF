package com.onepiece.ctf.controller;

import com.onepiece.ctf.service.loguetown.MarketService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

@Controller
public class PageController {

    private final MarketService marketService;

    public PageController(MarketService marketService) {
        this.marketService = marketService;
    }

    @GetMapping("/")
    public String index(Model model) {
        return "welcome";
    }


    @GetMapping("/welcome")
    public String welcomePage(){
        return "welcome";
    }

    @GetMapping("/loguetown")
    public String loguetown(){
        return "loguetown/loguetown";
    }

    @GetMapping("/loguetown/market")
    public String loguetownMarket(){
        return "loguetown/market";
    }

    @GetMapping("/loguetown/library")
    public String loguetownLibrary(){
        return "loguetown/library";
    }

    @GetMapping("/loguetown/hq")
    public String loguetownHq(HttpServletRequest request) {
        Boolean isMarine = (Boolean) request.getAttribute("isMarine");
        return Boolean.TRUE.equals(isMarine) ? "loguetown/hq" : "loguetown/hq_notallowed";
    }

    @GetMapping("/loguetown/hq/training")
    public String loguetownHqTraining(HttpServletRequest request) {
        Boolean isMarine = (Boolean) request.getAttribute("isMarine");
        return Boolean.TRUE.equals(isMarine) ? "loguetown/training" : "loguetown/hq_notallowed";
    }

    @GetMapping("/loguetown/hq/locker")
    public String loguetownHqLocker(HttpServletRequest request) {
        Boolean isMarine = (Boolean) request.getAttribute("isMarine");
        return Boolean.TRUE.equals(isMarine) ? "loguetown/locker" : "loguetown/hq_notallowed";
    }

    @GetMapping("/loguetown/hq/armory")
    public String loguetownHqArmory(HttpServletRequest request) {
        Boolean isMarine = (Boolean) request.getAttribute("isMarine");
        return Boolean.TRUE.equals(isMarine) ? "loguetown/armony" : "loguetown/hq_notallowed";
    }

    @GetMapping("/loguetown/hq/briefing")
    public String loguetownHqBriefing(HttpServletRequest request) {
        Boolean isMarine = (Boolean) request.getAttribute("isMarine");
        return Boolean.TRUE.equals(isMarine) ? "loguetown/briefing" : "loguetown/hq_notallowed";
    }

    @GetMapping("/loguetown/hq/infirmary")
    public String loguetownHqInfirmary(HttpServletRequest request) {
        Boolean isMarine = (Boolean) request.getAttribute("isMarine");
        return Boolean.TRUE.equals(isMarine) ? "loguetown/infirmary" : "loguetown/hq_notallowed";
    }

    @GetMapping("/loguetown/bar")
    public String loguetownBar(HttpServletRequest request) {
        return marketService.isChestUnlocked(request) ?"loguetown/bar" : "loguetown/bar_notallowed" ;
    }

    @GetMapping("/loguetown/port")
    public String loguetownPort(HttpServletRequest request) {
        return "loguetown/port" ;
    }

    @GetMapping("/loguetown/lh")
    public String loguetownLh(HttpServletRequest request) {
        return "loguetown/lh" ;
    }

    @GetMapping("/loguetown/at")
    public String loguetownAt(HttpServletRequest request) {
        return "loguetown/at" ;
    }

    @GetMapping(value = "/robots.txt", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> getRobotsTxt() throws IOException {
        ClassPathResource resource = new ClassPathResource("assets/robots.txt");
        String content = new BufferedReader(new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))
                .lines()
                .collect(Collectors.joining("\n"));
        return ResponseEntity.ok(content);
    }

}
