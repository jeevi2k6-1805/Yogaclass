package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Member;

@Service
public class MemberService {
    private final List<Member> store = new ArrayList<>();
    private final AtomicLong seq = new AtomicLong(1);

    public Member createMember(Member m) {
        if (m.getId() == null) m.setId(seq.getAndIncrement());
        store.add(m);
        return m;
    }

    public Member getMemberById(Long id) {
        return store.stream().filter(x -> x.getId().equals(id)).findFirst().orElseGet(() -> {
            Member m = new Member("User" + id, "user" + id + "@mail.com");
            m.setId(id);
            store.add(m);
            return m;
        });
    }

    public Member updateMember(Long id, Member m) {
        Member existing = getMemberById(id);
        existing.setName(m.getName());
        existing.setEmail(m.getEmail());
        return existing;
    }

    public List<Member> getAllMembers() {
        return Collections.unmodifiableList(store);
    }

    public List<Member> getMembersPage(int page, int size) {
        int from = Math.max(0, page * size);
        int to = Math.min(store.size(), from + size);
        if (from >= store.size()) return new ArrayList<>();
        return new ArrayList<>(store.subList(from, to));
    }
}
