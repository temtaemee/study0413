package com.kh.study00.member.repo;

import com.kh.study00.member.entity.MemberEntity;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class MemberRepo {

    private final EntityManager em;

    public void save(MemberEntity entity) {
        em.persist(entity);
    }

    public MemberEntity findById(Long id) {
        return em.find(MemberEntity.class, id);
    }
}