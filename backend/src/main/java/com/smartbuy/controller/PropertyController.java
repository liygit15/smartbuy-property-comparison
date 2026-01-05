package com.smartbuy.controller;

import com.smartbuy.model.Property;
import com.smartbuy.service.PropertyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/properties")
@CrossOrigin(origins = "${cors.allowed.origins}")
public class PropertyController {
    
    private final PropertyService propertyService;
    
    public PropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }
    
    @PostMapping
    public ResponseEntity<Property> addProperty(@RequestBody Map<String, Object> request) {
        Long profileId = Long.valueOf(request.get("profileId").toString());
        String address = request.get("address").toString();
        
        try {
            Property property = propertyService.addProperty(profileId, address);
            return ResponseEntity.ok(property);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/{profileId}")
    public ResponseEntity<List<Property>> getPropertiesByProfile(@PathVariable Long profileId) {
        List<Property> properties = propertyService.getPropertiesByProfile(profileId);
        return ResponseEntity.ok(properties);
    }
    
    @GetMapping("/{profileId}/ranked")
    public ResponseEntity<List<PropertyService.PropertyWithScore>> getRankedProperties(@PathVariable Long profileId) {
        List<PropertyService.PropertyWithScore> ranked = propertyService.getRankedProperties(profileId);
        return ResponseEntity.ok(ranked);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProperty(@PathVariable Long id) {
        try {
            propertyService.deleteProperty(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
