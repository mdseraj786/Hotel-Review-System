package com.gateway.filter;

import com.gateway.user.Rating;
import com.gateway.user.User;
import com.gateway.user.UserService;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

import java.util.Date;


@Component
@Slf4j
public class KeycloakUserSyncFilter implements WebFilter {
    @Autowired
    private UserService userService;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain){
        String userId = exchange.getRequest().getHeaders().getFirst("X-User-ID");
        String token = exchange.getRequest().getHeaders().getFirst("Authorization");
        User user = getUserDetails(token);
        if(userId == null){
            userId = user.getKeycloakId();
        }
        if (userId != null && token != null) {
            String finalUserId = userId;
            return userService.validateUser(userId,exchange)
                    .flatMap(exist -> {
                        if(!exist){
                            // register user

                            if(user != null){
                                return userService.registerUser(user)
                                        .then(Mono.empty());
                            }else{
                                return Mono.empty();
                            }
                        }
                        else{
                            log.info("User already exist, Skipping sync. ");
                            return Mono.empty();
                        }
                    })
                    .then(Mono.defer(() -> {
                        ServerHttpRequest mutateRequest = exchange.getRequest().mutate()
                                .header("X-User-ID", finalUserId)
                                .build();
                        return chain.filter(exchange.mutate().request(mutateRequest).build());
                    }));
        }
        return chain.filter(exchange);
    }

    private User getUserDetails(String token) {
        try {
            String tokenWithoutBearer = token.substring(7);
            SignedJWT signedJWT = SignedJWT.parse(tokenWithoutBearer);
            JWTClaimsSet claims = signedJWT.getJWTClaimsSet();

//            Date expirationTime = claims.getExpirationTime();
//            if(expirationTime.before(new Date())){
//                log.warn("Token Expired!");
//                return null;
//            }
            User user = new User();
            user.setEmail(claims.getStringClaim("email"));
            user.setKeycloakId(claims.getStringClaim("sub"));

            user.setRatings(null);
            log.info("this is get user details. ");
            user.setName(claims.getStringClaim("given_name")+ "  "+claims.getStringClaim("family_name"));
            return user;

        }catch (Exception e){
            log.info("here exception occur in get user details method ");
            e.printStackTrace();
            return null;
        }
    }

}
