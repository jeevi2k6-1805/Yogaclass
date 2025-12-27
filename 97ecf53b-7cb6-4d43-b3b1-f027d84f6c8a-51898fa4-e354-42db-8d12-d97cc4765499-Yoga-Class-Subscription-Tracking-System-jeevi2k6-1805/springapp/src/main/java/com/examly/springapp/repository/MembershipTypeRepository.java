package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.MembershipType;

@Repository
public interface MembershipTypeRepository extends JpaRepository<MembershipType, Long> {

    // JPQL: find by name
    @Query("SELECT m FROM MembershipType m WHERE m.typeName = :name")
    List<MembershipType> findByTypeName(String name);

    // Price range
    List<MembershipType> findByPriceBetween(double min, double max);

    // Duration greater than
    List<MembershipType> findByDurationInMonthsGreaterThan(int duration);

    // Price less than
    List<MembershipType> findByPriceLessThan(double price);
}
