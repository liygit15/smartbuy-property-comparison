package com.smartbuy.repository;

import com.smartbuy.model.BuyerProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BuyerProfileRepository extends JpaRepository<BuyerProfile, Long> {
}
