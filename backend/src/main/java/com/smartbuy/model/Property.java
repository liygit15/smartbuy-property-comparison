package com.smartbuy.model;

import jakarta.persistence.*;

@Entity
@Table(name = "properties")
public class Property {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private Long profileId;
    
    @Column(nullable = false)
    private String address;
    
    private String attomId;
    private String geoIdV4;
    
    private Integer bedrooms;
    private Integer bathrooms;
    private Integer squareFeet;
    private String propertyType;
    
    private Double avmValue;
    private Double schoolRating;
    private Integer crimeIndex;
    
    // Constructors
    public Property() {}
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getProfileId() { return profileId; }
    public void setProfileId(Long profileId) { this.profileId = profileId; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public String getAttomId() { return attomId; }
    public void setAttomId(String attomId) { this.attomId = attomId; }
    
    public String getGeoIdV4() { return geoIdV4; }
    public void setGeoIdV4(String geoIdV4) { this.geoIdV4 = geoIdV4; }
    
    public Integer getBedrooms() { return bedrooms; }
    public void setBedrooms(Integer bedrooms) { this.bedrooms = bedrooms; }
    
    public Integer getBathrooms() { return bathrooms; }
    public void setBathrooms(Integer bathrooms) { this.bathrooms = bathrooms; }
    
    public Integer getSquareFeet() { return squareFeet; }
    public void setSquareFeet(Integer squareFeet) { this.squareFeet = squareFeet; }
    
    public String getPropertyType() { return propertyType; }
    public void setPropertyType(String propertyType) { this.propertyType = propertyType; }
    
    public Double getAvmValue() { return avmValue; }
    public void setAvmValue(Double avmValue) { this.avmValue = avmValue; }
    
    public Double getSchoolRating() { return schoolRating; }
    public void setSchoolRating(Double schoolRating) { this.schoolRating = schoolRating; }
    
    public Integer getCrimeIndex() { return crimeIndex; }
    public void setCrimeIndex(Integer crimeIndex) { this.crimeIndex = crimeIndex; }
}
