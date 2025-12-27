package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.MembershipType;
import com.examly.springapp.service.MembershipTypeService;

@RestController
@RequestMapping("/api/membership-types")
public class MembershipTypeController {

    @Autowired
    private MembershipTypeService service;

    // CREATE
    @PostMapping
    public ResponseEntity<MembershipType> create(@RequestBody MembershipType type) {
        return new ResponseEntity<>(service.createMembershipType(type), HttpStatus.CREATED);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<MembershipType> update(
            @PathVariable Long id,
            @RequestBody MembershipType type) {
        return ResponseEntity.ok(service.updateMembershipType(id, type));
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<MembershipType>> getAll() {
        return ResponseEntity.ok(service.getAllMembershipTypes());
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<MembershipType> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getMembershipTypeById(id));
    }

    // JPQL: GET BY NAME
    @GetMapping("/name/{name}")
    public ResponseEntity<?> getByName(@PathVariable String name) {
        List<MembershipType> types = service.getByName(name);
        if (types.isEmpty()) {
            return ResponseEntity.status(204).body("No membership types found");
        }
        return ResponseEntity.ok(types);
    }

    // PRICE RANGE
    @GetMapping("/price")
    public ResponseEntity<List<MembershipType>> getByPriceRange(
            @RequestParam double min,
            @RequestParam double max) {
        return ResponseEntity.ok(service.getByPriceRange(min, max));
    }

    // PRICE LESS THAN
    @GetMapping("/price-less/{price}")
    public ResponseEntity<?> getByPriceLessThan(@PathVariable double price) {
        List<MembershipType> types = service.getByPriceLessThan(price);
        if (types.isEmpty()) {
            return ResponseEntity.status(204).body("No membership types found");
        }
        return ResponseEntity.ok(types);
    }

    // DURATION GREATER THAN
    @GetMapping("/duration-greater/{months}")
    public ResponseEntity<?> getByDuration(@PathVariable int months) {
        List<MembershipType> types = service.getByDurationGreaterThan(months);
        if (types.isEmpty()) {
            return ResponseEntity.status(204).body("No membership types found with duration greater than " + months);
        }
        return ResponseEntity.ok(types);
    }
}
