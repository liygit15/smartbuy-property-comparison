package com.smartbuy.controller;

import com.smartbuy.model.BuyerProfile;
import com.smartbuy.repository.BuyerProfileRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/buyer-profile")
@CrossOrigin(origins = "${cors.allowed.origins}")
public class BuyerProfileController {
    
    private final BuyerProfileRepository profileRepository;
    
    public BuyerProfileController(BuyerProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }
    
    @PostMapping
    public ResponseEntity<BuyerProfile> createOrUpdateProfile(@RequestBody BuyerProfile profile) {
        BuyerProfile saved = profileRepository.save(profile);
        return ResponseEntity.ok(saved);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<BuyerProfile> getProfile(@PathVariable Long id) {
        return profileRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
