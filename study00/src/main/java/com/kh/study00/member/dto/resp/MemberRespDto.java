package com.kh.study00.member.dto.resp;

import com.kh.study00.member.entity.MemberEntity;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class MemberRespDto {

    private Long id;
    private String username;
    private String nick;
    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;


    public static MemberRespDto from(MemberEntity memberEntity) {
        return MemberRespDto.builder()
                .id(memberEntity.getId())
                .username(memberEntity.getUsername())
                .nick(memberEntity.getNick())
                .createdAt(memberEntity.getCreatedAt())
                .modifiedAt(memberEntity.getModifiedAt())
                .build();
    }
}

