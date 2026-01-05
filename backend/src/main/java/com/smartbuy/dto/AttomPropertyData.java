package com.smartbuy.dto;

public class AttomPropertyData {
    private String attomId;
    private String geoIdV4;
    private Integer bedrooms;
    private Integer bathrooms;
    private Integer squareFeet;
    private String propertyType;
    private Double avmValue;
    private Double schoolRating;
    private Integer crimeIndex;
    
    public AttomPropertyData() {}
    
    // Getters
    public String getAttomId() { return attomId; }
    public String getGeoIdV4() { return geoIdV4; }
    public Integer getBedrooms() { return bedrooms; }
    public Integer getBathrooms() { return bathrooms; }
    public Integer getSquareFeet() { return squareFeet; }
    public String getPropertyType() { return propertyType; }
    public Double getAvmValue() { return avmValue; }
    public Double getSchoolRating() { return schoolRating; }
    public Integer getCrimeIndex() { return crimeIndex; }
    
    // Setters
    public void setAttomId(String attomId) { this.attomId = attomId; }
    public void setGeoIdV4(String geoIdV4) { this.geoIdV4 = geoIdV4; }
    public void setBedrooms(Integer bedrooms) { this.bedrooms = bedrooms; }
    public void setBathrooms(Integer bathrooms) { this.bathrooms = bathrooms; }
    public void setSquareFeet(Integer squareFeet) { this.squareFeet = squareFeet; }
    public void setPropertyType(String propertyType) { this.propertyType = propertyType; }
    public void setAvmValue(Double avmValue) { this.avmValue = avmValue; }
    public void setSchoolRating(Double schoolRating) { this.schoolRating = schoolRating; }
    public void setCrimeIndex(Integer crimeIndex) { this.crimeIndex = crimeIndex; }
}
