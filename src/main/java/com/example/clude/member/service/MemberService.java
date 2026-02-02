package com.example.clude.member.service;

import com.example.clude.NotFoundException;
import com.example.clude.member.dto.CreateMemberRequest;
import com.example.clude.member.dto.CreateMemberResponse;
import com.example.clude.member.dto.GetMemberResponse;
import com.example.clude.member.entity.Member;
import com.example.clude.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class MemberService {
    private final MemberRepository memberRepository;

    @Transactional
    public CreateMemberResponse save(CreateMemberRequest request){
        Member member = new Member(
                request.getName(),
                request.getAge(),
                request.getMbti()
        );
        Member saveMember = memberRepository.save(member);
        return new CreateMemberResponse(
                saveMember.getId(),
                saveMember.getName(),
                saveMember.getAge(),
                saveMember.getMbti()
        );
    }

    @Transactional(readOnly = true)
    public GetMemberResponse getOne(Long teamId){
        Member member = memberRepository.findById(teamId).orElseThrow(
                () -> new NotFoundException("팀원이 없습니다.")
        );

        return new GetMemberResponse(
                member.getId(),
                member.getName(),
                member.getAge(),
                member.getMbti()
        );
    }
}
