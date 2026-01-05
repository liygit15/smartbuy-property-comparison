-- Create database
-- Run this separately: CREATE DATABASE smartbuy;

-- Buyer Profiles Table
CREATE TABLE IF NOT EXISTS buyer_profiles (
    id BIGSERIAL PRIMARY KEY,
    max_price DOUBLE PRECISION NOT NULL,
    max_monthly_payment DOUBLE PRECISION,
    min_bedrooms INTEGER NOT NULL,
    min_bathrooms INTEGER NOT NULL,
    needs_school BOOLEAN NOT NULL,
    priority_mode VARCHAR(50) NOT NULL
);

-- Properties Table
CREATE TABLE IF NOT EXISTS properties (
    id BIGSERIAL PRIMARY KEY,
    profile_id BIGINT NOT NULL,
    address VARCHAR(500) NOT NULL,
    attom_id VARCHAR(100),
    geo_id_v4 VARCHAR(100),
    bedrooms INTEGER,
    bathrooms INTEGER,
    square_feet INTEGER,
    property_type VARCHAR(100),
    avm_value DOUBLE PRECISION,
    school_rating DOUBLE PRECISION,
    crime_index INTEGER,
    FOREIGN KEY (profile_id) REFERENCES buyer_profiles(id) ON DELETE CASCADE
);

-- Property Scores Table
CREATE TABLE IF NOT EXISTS property_scores (
    id BIGSERIAL PRIMARY KEY,
    property_id BIGINT NOT NULL UNIQUE,
    total_score DOUBLE PRECISION NOT NULL,
    price_score DOUBLE PRECISION NOT NULL,
    space_score DOUBLE PRECISION NOT NULL,
    crime_score DOUBLE PRECISION NOT NULL,
    school_score DOUBLE PRECISION NOT NULL,
    explanation TEXT,
    is_deal_breaker BOOLEAN,
    FOREIGN KEY (property_id) REFERENCES properties(id) ON DELETE CASCADE
);

-- Indexes for performance
CREATE INDEX IF NOT EXISTS idx_properties_profile_id ON properties(profile_id);
CREATE INDEX IF NOT EXISTS idx_property_scores_property_id ON property_scores(property_id);
