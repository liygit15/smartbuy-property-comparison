package com.smartbuy.model;

import jakarta.persistence.*;

@Entity
@Table(name = "buyer_profiles")
public class BuyerProfile {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private Double maxPrice;
    
    private Double maxMonthlyPayment;
    
    @Column(nullable = false)
    private Integer minBedrooms;
    
    @Column(nullable = false)
    private Integer minBathrooms;
    
    @Column(nullable = false)
    private Boolean needsSchool;
    
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private PriorityMode priorityMode;
    
    public enum PriorityMode {
        BALANCED,
        BUDGET_DRIVEN,
        SAFETY_FIRST,
        EDUCATION_FIRST
    }
    
    // Constructors
    public BuyerProfile() {}
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Double getMaxPrice() { return maxPrice; }
    public void setMaxPrice(Double maxPrice) { this.maxPrice = maxPrice; }
    
    public Double getMaxMonthlyPayment() { return maxMonthlyPayment; }
    public void setMaxMonthlyPayment(Double maxMonthlyPayment) { this.maxMonthlyPayment = maxMonthlyPayment; }
    
    public Integer getMinBedrooms() { return minBedrooms; }
    public void setMinBedrooms(Integer minBedrooms) { this.minBedrooms = minBedrooms; }
    
    public Integer getMinBathrooms() { return minBathrooms; }
    public void setMinBathrooms(Integer minBathrooms) { this.minBathrooms = minBathrooms; }
    
    public Boolean getNeedsSchool() { return needsSchool; }
    public void setNeedsSchool(Boolean needsSchool) { this.needsSchool = needsSchool; }
    
    public PriorityMode getPriorityMode() { return priorityMode; }
    public void setPriorityMode(PriorityMode priorityMode) { this.priorityMode = priorityMode; }
    
    public double[] getWeights() {
        return switch (priorityMode) {
            case BALANCED -> new double[]{0.40, 0.25, 0.20, 0.15};
            case BUDGET_DRIVEN -> new double[]{0.50, 0.20, 0.20, 0.10};
            case SAFETY_FIRST -> new double[]{0.25, 0.15, 0.50, 0.10};
            case EDUCATION_FIRST -> new double[]{0.20, 0.15, 0.15, 0.50};
        };
    }
}
