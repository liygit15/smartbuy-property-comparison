package com.smartbuy.service;

import com.smartbuy.dto.AttomPropertyData;
import com.smartbuy.model.BuyerProfile;
import com.smartbuy.model.Property;
import com.smartbuy.model.PropertyScore;
import com.smartbuy.repository.BuyerProfileRepository;
import com.smartbuy.repository.PropertyRepository;
import com.smartbuy.repository.PropertyScoreRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PropertyService {
    
    private final PropertyRepository propertyRepository;
    private final PropertyScoreRepository scoreRepository;
    private final BuyerProfileRepository profileRepository;
    private final AttomApiService attomApiService;
    private final ScoringEngine scoringEngine;
    
    public PropertyService(PropertyRepository propertyRepository, 
                          PropertyScoreRepository scoreRepository,
                          BuyerProfileRepository profileRepository,
                          AttomApiService attomApiService,
                          ScoringEngine scoringEngine) {
        this.propertyRepository = propertyRepository;
        this.scoreRepository = scoreRepository;
        this.profileRepository = profileRepository;
        this.attomApiService = attomApiService;
        this.scoringEngine = scoringEngine;
    }
    
    /**
     * Add a new property by address and calculate its score
     */
    @Transactional
    public Property addProperty(Long profileId, String address) {
        System.out.println("Adding property for profile " + profileId + " with address: " + address);
        
        // Verify profile exists
        BuyerProfile profile = profileRepository.findById(profileId)
                .orElseThrow(() -> new RuntimeException("Buyer profile not found"));
        
        // Fetch property data from ATTOM API
        AttomPropertyData apiData = attomApiService.fetchPropertyData(address);
        
        // Create and save property
        Property property = new Property();
        property.setProfileId(profileId);
        property.setAddress(address);
        property.setAttomId(apiData.getAttomId());
        property.setGeoIdV4(apiData.getGeoIdV4());
        property.setBedrooms(apiData.getBedrooms());
        property.setBathrooms(apiData.getBathrooms());
        property.setSquareFeet(apiData.getSquareFeet());
        property.setPropertyType(apiData.getPropertyType());
        property.setAvmValue(apiData.getAvmValue());
        property.setSchoolRating(apiData.getSchoolRating());
        property.setCrimeIndex(apiData.getCrimeIndex());
        
        property = propertyRepository.save(property);
        
        // Recalculate scores for all properties in this profile
        recalculateScores(profileId);
        
        return property;
    }
    
    /**
     * Get all properties for a profile
     */
    public List<Property> getPropertiesByProfile(Long profileId) {
        return propertyRepository.findByProfileId(profileId);
    }
    
    /**
     * Get ranked list of properties with scores
     */
    public List<PropertyWithScore> getRankedProperties(Long profileId) {
        List<Property> properties = propertyRepository.findByProfileId(profileId);
        
        return properties.stream()
                .map(property -> {
                    PropertyScore score = scoreRepository.findByPropertyId(property.getId())
                            .orElse(null);
                    return new PropertyWithScore(property, score);
                })
                .sorted((a, b) -> Double.compare(
                        b.getScore() != null ? b.getScore().getTotalScore() : 0,
                        a.getScore() != null ? a.getScore().getTotalScore() : 0
                ))
                .toList();
    }
    
    /**
     * Delete a property
     */
    @Transactional
    public void deleteProperty(Long propertyId) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new RuntimeException("Property not found"));
        
        Long profileId = property.getProfileId();
        
        // Delete score
        scoreRepository.deleteByPropertyId(propertyId);
        
        // Delete property
        propertyRepository.deleteById(propertyId);
        
        // Recalculate remaining properties
        recalculateScores(profileId);
    }
    
    /**
     * Recalculate scores for all properties in a profile
     */
    @Transactional
    public void recalculateScores(Long profileId) {
        System.out.println("Recalculating scores for profile " + profileId);
        
        
        BuyerProfile profile = profileRepository.findById(profileId)
                .orElseThrow(() -> new RuntimeException("Buyer profile not found"));
        
        List<Property> properties = propertyRepository.findByProfileId(profileId);
        
        for (Property property : properties) {
            PropertyScore score = scoringEngine.calculateScore(property, profile, properties);
            
            // Update or create score
            PropertyScore existingScore = scoreRepository.findByPropertyId(property.getId())
                    .orElse(new PropertyScore());
            
            existingScore.setPropertyId(property.getId());
            existingScore.setTotalScore(score.getTotalScore());
            existingScore.setPriceScore(score.getPriceScore());
            existingScore.setSpaceScore(score.getSpaceScore());
            existingScore.setCrimeScore(score.getCrimeScore());
            existingScore.setSchoolScore(score.getSchoolScore());
            existingScore.setExplanation(score.getExplanation());
            existingScore.setIsDealBreaker(score.getIsDealBreaker());
            
            scoreRepository.save(existingScore);
        }
    }
    
    /**
     * DTO for property with its score
     */
    public static class PropertyWithScore {
        private final Property property;
        private final PropertyScore score;
        
        public PropertyWithScore(Property property, PropertyScore score) {
            this.property = property;
            this.score = score;
        }
        
        public Property getProperty() {
            return property;
        }
        
        public PropertyScore getScore() {
            return score;
        }
    }
}
