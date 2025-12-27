package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Membership;
import com.examly.springapp.service.MembershipService;

@RestController
@RequestMapping("/memberships")  // ✅ REQUIRED
public class MembershipController {

    @Autowired
    private MembershipService membershipService;

    @GetMapping("/{id}")   // ✅ PathVariable REQUIRED
    public ResponseEntity<Membership> getMembershipById(@PathVariable Long id) {
        return ResponseEntity.ok(membershipService.getMembershipById(id));
    }
}
