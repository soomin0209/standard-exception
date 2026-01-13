package com.standardexception.controller;

import com.standardexception.dto.MemberDto;
import com.standardexception.exception.CustomException;
import com.standardexception.exception.ErrorCode;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RequestMapping("/api")
@RestController
@RequiredArgsConstructor
public class MemberController {

    private final List<MemberDto> members = new ArrayList<>();

    @PostMapping("/sign-up")
    public ResponseEntity<String> signup(@Valid @RequestBody MemberDto dto) {
        if (members.size() >= 10) {
            throw new CustomException(ErrorCode.USER_LIMIT_EXCEEDED);
        }
        members.add(dto);
        return ResponseEntity.ok("회원가입이 완료되었습니다.");
    }

    @GetMapping("/check")
    public ResponseEntity<String> check(@RequestParam String memberName) {
        if (memberName == null || memberName.length() < 2) {
            throw new CustomException(ErrorCode.INVALID_NAME);
        }
        if (members.stream().anyMatch(memberDto -> memberDto.getName().equals(memberName))) {
            throw new CustomException(ErrorCode.DUPLICATE_NAME);
        }
        return ResponseEntity.ok("사용 가능한 이름입니다.");
    }
}
