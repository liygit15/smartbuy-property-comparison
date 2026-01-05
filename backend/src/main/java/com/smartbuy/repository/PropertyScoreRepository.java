package com.smartbuy.repository;

import com.smartbuy.model.PropertyScore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PropertyScoreRepository extends JpaRepository<PropertyScore, Long> {
    Optional<PropertyScore> findByPropertyId(Long propertyId);
    void deleteByPropertyId(Long propertyId);
}
