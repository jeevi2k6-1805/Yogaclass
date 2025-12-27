package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.MembershipType;
import com.examly.springapp.repository.MembershipTypeRepository;

@Service
public class MembershipTypeService {

    @Autowired
    private MembershipTypeRepository repository;

    public MembershipType createMembershipType(MembershipType type) {
        return repository.save(type);
    }

    public MembershipType updateMembershipType(Long id, MembershipType type) {
        MembershipType existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Not Found"));

        existing.setTypeName(type.getTypeName());
        existing.setPrice(type.getPrice());
        existing.setDurationInMonths(type.getDurationInMonths());

        return repository.save(existing);
    }

    public List<MembershipType> getAllMembershipTypes() {
        return repository.findAll();
    }

    public MembershipType getMembershipTypeById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Not Found"));
    }

    public List<MembershipType> getByName(String name) {
        return repository.findByTypeName(name);
    }

    public List<MembershipType> getByPriceRange(double min, double max) {
        return repository.findByPriceBetween(min, max);
    }

    public List<MembershipType> getByDurationGreaterThan(int duration) {
        return repository.findByDurationInMonthsGreaterThan(duration);
    }

    public List<MembershipType> getByPriceLessThan(double price) {
        return repository.findByPriceLessThan(price);
    }
}
