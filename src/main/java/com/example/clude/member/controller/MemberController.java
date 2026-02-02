package com.example.clude.member.controller;

import com.example.clude.member.dto.CreateMemberRequest;
import com.example.clude.member.dto.CreateMemberResponse;
import com.example.clude.member.dto.GetMemberResponse;
import com.example.clude.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;

    @PostMapping("/api/members")
    public ResponseEntity<CreateMemberResponse> create(@RequestBody CreateMemberRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(memberService.save(request));
    }

    @GetMapping("/api/members/{memberId}")
    public ResponseEntity<GetMemberResponse> getOne(@PathVariable Long memberId) {
        return ResponseEntity.status(HttpStatus.OK).body(memberService.getOne(memberId));
    }
}
