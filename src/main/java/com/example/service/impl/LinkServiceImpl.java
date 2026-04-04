package com.example.service.impl;

import com.example.service.LinkService;
import com.example.mapper.LinkMapper;
import com.example.entity.Link;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.concurrent.TimeUnit;

@Service
public class LinkServiceImpl implements LinkService {

    @Autowired
    private LinkMapper linkMapper;
    @Autowired
    private StringRedisTemplate redisTemplate;

    //简单生成短码
    private String generateCode(String url){
        return Integer.toHexString(url.hashCode());
    }

    @Override
    @Transactional
    public String createShortLink(String longUrl) {
        String shortCode = generateCode(longUrl);
        Link link = new Link();
        link.setShortCode(shortCode);
        link.setLongUrl(longUrl);
        link.setClickCount(0);
        linkMapper.insert(link);

        //缓存短链映射（1小时过期）
        redisTemplate.opsForValue().set("link:" + shortCode, longUrl, 1, TimeUnit.HOURS);
        //初始化排行榜(点击次数0)
        redisTemplate.opsForZSet().add("link:rank",shortCode,0);

        return shortCode;
    }


    @Override
    public String getLongUrl(String shortCode) {
        //先从缓存取
        String longUrl = redisTemplate.opsForValue().get("link:" + shortCode);
        if (longUrl == null) {
            Link link = linkMapper.findByShortCode(shortCode);
            if (link != null) {
                longUrl = link.getLongUrl();
                //回写缓存
                redisTemplate.opsForValue().set("link:"+shortCode,longUrl, 1, TimeUnit.HOURS);
            }
        }
        return longUrl;
    }

    @Override
    public void recordClick(String shortCode) {
        //Redis 原子递增：点击计数
        redisTemplate.opsForValue().increment("click:"+shortCode);
        
        //更新排行榜(增加1分)
        redisTemplate.opsForZSet().incrementScore("link:rank", shortCode, 1);
    }

    @Override
    public Long getClick(String shortCode) {
        String countStr = redisTemplate.opsForValue().get("click:" + shortCode);
        if (countStr != null) {
            return Long.parseLong(countStr);
        }
        //降级查DB
        Link link = linkMapper.findByShortCode(shortCode);
        return  countStr == null ? 0L : link.getClickCount().longValue();
    }
}
