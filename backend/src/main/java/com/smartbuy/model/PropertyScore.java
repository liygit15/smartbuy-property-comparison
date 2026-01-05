package com.smartbuy.model;

import jakarta.persistence.*;

@Entity
@Table(name = "property_scores")
public class PropertyScore {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private Long propertyId;
    
    @Column(nullable = false)
    private Double totalScore;
    
    @Column(nullable = false)
    private Double priceScore;
    
    @Column(nullable = false)
    private Double spaceScore;
    
    @Column(nullable = false)
    private Double crimeScore;
    
    @Column(nullable = false)
    private Double schoolScore;
    
    @Column(columnDefinition = "TEXT")
    private String explanation;
    
    private Boolean isDealBreaker;
    
    // Constructors
    public PropertyScore() {}
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getPropertyId() { return propertyId; }
    public void setPropertyId(Long propertyId) { this.propertyId = propertyId; }
    
    public Double getTotalScore() { return totalScore; }
    public void setTotalScore(Double totalScore) { this.totalScore = totalScore; }
    
    public Double getPriceScore() { return priceScore; }
    public void setPriceScore(Double priceScore) { this.priceScore = priceScore; }
    
    public Double getSpaceScore() { return spaceScore; }
    public void setSpaceScore(Double spaceScore) { this.spaceScore = spaceScore; }
    
    public Double getCrimeScore() { return crimeScore; }
    public void setCrimeScore(Double crimeScore) { this.crimeScore = crimeScore; }
    
    public Double getSchoolScore() { return schoolScore; }
    public void setSchoolScore(Double schoolScore) { this.schoolScore = schoolScore; }
    
    public String getExplanation() { return explanation; }
    public void setExplanation(String explanation) { this.explanation = explanation; }
    
    public Boolean getIsDealBreaker() { return isDealBreaker; }
    public void setIsDealBreaker(Boolean isDealBreaker) { this.isDealBreaker = isDealBreaker; }
}
