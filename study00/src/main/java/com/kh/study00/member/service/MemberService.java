package com.kh.study00.member.service;

import com.kh.study00.member.dto.req.MemberReqDto;
import com.kh.study00.member.dto.resp.MemberRespDto;
import com.kh.study00.member.entity.MemberEntity;
import com.kh.study00.member.repo.MemberRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
@Slf4j
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepo memberRepo;

    @Transactional
    public void join(MemberReqDto reqDto) {
        MemberEntity entity = reqDto.toEntity();
        memberRepo.save(entity);
    }

    public MemberRespDto findById(Long id) {
        MemberEntity entity = memberRepo.findById(id);
        return MemberRespDto.from(entity);
    }
}
