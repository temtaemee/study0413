package com.kh.study00.member.dto.req;

import com.kh.study00.member.entity.MemberEntity;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public class MemberReqDto {

    private String username;
    private String password;
    private String nick;

    public MemberEntity toEntity() {
        return MemberEntity.builder()
                .username(username)
                .password(password)
                .nick(nick)
                .build();
    }
}