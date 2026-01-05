package com.smartbuy.service;

import com.smartbuy.dto.AttomPropertyData;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
public class AttomApiService {
    
    private final WebClient webClient;
    
    @Value("${attom.api.key:mock}")
    private String apiKey;
    
    public AttomApiService(@Value("${attom.api.baseurl:http://mock}") String baseUrl) {
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .build();
    }
    
    /**
     * Fetches property data - in mock mode this returns fake data
     */
    public AttomPropertyData fetchPropertyData(String address) {
        // For now, return mock data
        System.out.println("🎭 MOCK MODE: Generating fake data for: " + address);
        
        AttomPropertyData data = new AttomPropertyData();
        data.setAttomId("MOCK-" + Math.abs(address.hashCode()));
        data.setGeoIdV4("GEO-12345");
        data.setBedrooms(3);
        data.setBathrooms(2);
        data.setSquareFeet(1800);
        data.setPropertyType("Single Family");
        data.setAvmValue(650000.0);
        data.setSchoolRating(7.5);
        data.setCrimeIndex(35);
        
        System.out.println("✅ Generated mock data: " + data.getBedrooms() + " beds, $" + data.getAvmValue());
        
        return data;
    }
}
