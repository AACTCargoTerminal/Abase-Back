package com.aact.common.secureBean;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping
@Validated
@RequiredArgsConstructor
public class DefController {
    @GetMapping(value = "/")
    public ResponseEntity<?> base() {
        return ResponseEntity.ok("성공");
    }
    @GetMapping("/csrf")
    public ResponseEntity<?> csrf(CsrfToken token) {

        return ResponseEntity.ok(Map.of(
                "token", token.getToken(),
                "headerName", token.getHeaderName()
        ));
    }
}
