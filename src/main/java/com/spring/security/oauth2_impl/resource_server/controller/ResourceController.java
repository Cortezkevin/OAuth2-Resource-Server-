package com.spring.security.oauth2_impl.resource_server.controller;

import com.spring.security.oauth2_impl.resource_server.dto.ResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/resource")
public class ResourceController {

    @GetMapping("/user")
    public ResponseEntity<ResponseDTO> user(Authentication authentication){
        return ResponseEntity.ok(new ResponseDTO("Hello " + authentication.getName()));
    }

    @GetMapping("/admin")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ResponseDTO> admin(Authentication authentication){
        return ResponseEntity.ok(new ResponseDTO("Hello Mr." + authentication.getName()));
    }
}
