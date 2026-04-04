package com.example.service;

public interface LinkService {
    String createShortLink(String LongUrl);
    String getLongUrl(String shortCode);
    void recordClick(String shortCode);
    Long getClick(String shortCode);
}
