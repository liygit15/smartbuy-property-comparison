package com.smartbuy.service;

import com.smartbuy.model.BuyerProfile;
import com.smartbuy.model.Property;
import com.smartbuy.model.PropertyScore;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScoringEngine {
    
    public PropertyScore calculateScore(Property property, BuyerProfile profile, List<Property> allProperties) {
        PropertyScore score = new PropertyScore();
        score.setPropertyId(property.getId());
        
        // Calculate individual dimension scores
        double priceScore = calculatePriceScore(property, allProperties);
        double spaceScore = calculateSpaceScore(property, profile);
        double crimeScore = calculateCrimeScore(property);
        double schoolScore = calculateSchoolScore(property, profile);
        
        score.setPriceScore(priceScore);
        score.setSpaceScore(spaceScore);
        score.setCrimeScore(crimeScore);
        score.setSchoolScore(schoolScore);
        
        // Apply dynamic weighting
        double[] weights = profile.getWeights();
        double totalScore = (priceScore * weights[0]) + 
                           (spaceScore * weights[1]) + 
                           (crimeScore * weights[2]) + 
                           (schoolScore * weights[3]);
        
        // Apply deal breaker logic
        boolean isDealBreaker = (spaceScore == 0.0 || crimeScore == 0.0);
        if (isDealBreaker) {
            totalScore = Math.min(totalScore, 40.0);
        }
        
        score.setTotalScore(totalScore);
        score.setIsDealBreaker(isDealBreaker);
        score.setExplanation(generateExplanation(priceScore, spaceScore, crimeScore, schoolScore, 
                                                  totalScore, isDealBreaker, profile));
        
        return score;
    }
    
    private double calculatePriceScore(Property property, List<Property> allProperties) {
        if (property.getAvmValue() == null) {
            return 60.0;
        }
        
        double avgAvm = allProperties.stream()
                .filter(p -> p.getAvmValue() != null)
                .mapToDouble(Property::getAvmValue)
                .average()
                .orElse(property.getAvmValue());
        
        double delta = Math.abs(property.getAvmValue() - avgAvm) / avgAvm;
        
        if (delta < 0.05) return 100.0;
        if (delta < 0.10) return 90.0;
        if (delta < 0.15) return 80.0;
        if (delta < 0.20) return 70.0;
        return 60.0;
    }
    
    private double calculateSpaceScore(Property property, BuyerProfile profile) {
        double score = 100.0;
        
        if (property.getBedrooms() != null) {
            int missingBedrooms = Math.max(0, profile.getMinBedrooms() - property.getBedrooms());
            score -= missingBedrooms * 50.0;
        }
        
        if (property.getBathrooms() != null) {
            int missingBathrooms = Math.max(0, profile.getMinBathrooms() - property.getBathrooms());
            score -= missingBathrooms * 15.0;
        }
        
        return Math.max(0.0, score);
    }
    
    private double calculateCrimeScore(Property property) {
        if (property.getCrimeIndex() == null) {
            return 75.0;
        }
        
        int crimeIndex = property.getCrimeIndex();
        
        if (crimeIndex < 35) return 100.0;
        if (crimeIndex < 50) return 90.0;
        if (crimeIndex < 65) return 75.0;
        if (crimeIndex < 80) return 60.0;
        return 0.0;
    }
    
    private double calculateSchoolScore(Property property, BuyerProfile profile) {
        if (!profile.getNeedsSchool()) {
            return 100.0;
        }
        
        if (property.getSchoolRating() != null) {
            return property.getSchoolRating() * 10.0;
        }
        
        return 50.0;
    }
    
    private String generateExplanation(double priceScore, double spaceScore, double crimeScore, 
                                       double schoolScore, double totalScore, boolean isDealBreaker,
                                       BuyerProfile profile) {
        StringBuilder explanation = new StringBuilder();
        
        explanation.append(String.format("Total Score: %.1f/100\n\n", totalScore));
        
        if (isDealBreaker) {
            explanation.append("⚠️ DEAL BREAKER: ");
            if (spaceScore == 0.0) {
                explanation.append("Property does not meet minimum space requirements. ");
            }
            if (crimeScore == 0.0) {
                explanation.append("Crime index is too high (≥80). ");
            }
            explanation.append("Total score capped at 40.\n\n");
        }
        
        explanation.append("Score Breakdown:\n");
        explanation.append(String.format("• Price Fit: %.1f/100\n", priceScore));
        explanation.append(String.format("• Space Fit: %.1f/100\n", spaceScore));
        explanation.append(String.format("• Crime Safety: %.1f/100\n", crimeScore));
        explanation.append(String.format("• School Quality: %.1f/100\n", schoolScore));
        explanation.append(String.format("\nPriority Mode: %s", profile.getPriorityMode()));
        
        return explanation.toString();
    }
}
