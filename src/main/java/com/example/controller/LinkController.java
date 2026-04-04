package com.example.controller;

import com.example.service.LinkService;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Set;

@RestController
public class LinkController {

    @Autowired
    private LinkService linkService;
    @Autowired
    private StringRedisTemplate redisTemplate;

    //生成短链接：POST /shorten?url=xxx
    @PostMapping("/shorten")
    public String shorten(@RequestParam String url){
        return linkService.createShortLink(url);
    }

    //访问短链：GET /{shortCode}-> 重定向
    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirect(@PathVariable String shortCode){
        String longUrl = linkService.getLongUrl(shortCode);
        if (longUrl == null) {
            return ResponseEntity.notFound().build();
        }
        //记录点击
        linkService.recordClick(shortCode);
        return ResponseEntity.status(HttpStatus.FOUND).location(URI.create(longUrl)).build();
    }

    //查看点击次数：GET /count/{shortCode}
    @GetMapping("/count/{shortCode}")
    public Long getCount(@PathVariable String shortCode){
        return linkService.getClick(shortCode);
    }

    //排行榜:GET /rank?top=10
    @GetMapping("/rank")
    public Set<String> getRank(@RequestParam(defaultValue = "10") int top ){
        return redisTemplate.opsForZSet().reverseRange("link:rank", 0, top -1);
    }
}
