package com.kh.study00.member.controller;

import com.kh.study00.member.dto.req.MemberReqDto;
import com.kh.study00.member.dto.resp.MemberRespDto;
import com.kh.study00.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/member")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin
public class MemberApiController {

    private final MemberService memberService;

    @PostMapping
    public ResponseEntity<Void> join(@RequestBody MemberReqDto reqDto) {
        log.info("Member join request: {}", reqDto);

        memberService.join(reqDto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("{id}")
    public ResponseEntity<MemberRespDto> findById(@PathVariable Long id) {
        log.info("Member find request: {}", id);

        MemberRespDto dto = memberService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }

}