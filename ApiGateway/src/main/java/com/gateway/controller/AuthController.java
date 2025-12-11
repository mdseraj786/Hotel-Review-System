package com.gateway.controller;

import com.gateway.model.AuthResponse;
import com.gateway.model.UserDto;
import com.gateway.service.KeycloakAdminService;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@Data
@Slf4j
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private KeycloakAdminService keycloakAdminService;

    @PostMapping("/register")
    public Mono<ResponseEntity<String>> register(@RequestBody UserDto userDto) {
        keycloakAdminService.saveToDb(userDto); // Save to your DB (here you can save the data to db, but I only print data)
        return (keycloakAdminService.createUserInKeycloak(
                userDto.getEmail(),
                userDto.getFirstName(),
                userDto.getLastName(),
                userDto.getPassword()
        ))
                .thenReturn(ResponseEntity.ok("User created successfully"));
    }


    @GetMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RegisteredOAuth2AuthorizedClient("keycloak") OAuth2AuthorizedClient client,
            @AuthenticationPrincipal OidcUser user,
            Model model
    ) {
        log.info("user email id : {}", user.getEmail());

        AuthResponse authResponse = new AuthResponse();

        //setting email to auth-response
        authResponse.setUserId(user.getEmail());

        //setting toke to auth response
        authResponse.setAccessToken(client.getAccessToken().getTokenValue());

        authResponse.setRefreshToken(client.getRefreshToken().getTokenValue());

        authResponse.setExpireAt(client.getAccessToken().getExpiresAt().getEpochSecond());

        List<String> authorities = user.getAuthorities().stream().map(grantedAuthority -> {
            return grantedAuthority.getAuthority();
        }).collect(Collectors.toList());

        authResponse.setAuthorities(authorities);
        return ResponseEntity.ok(authResponse);
    }
}
