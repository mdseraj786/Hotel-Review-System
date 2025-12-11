package com.gateway.service;

import com.gateway.model.UserDto;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class KeycloakAdminService {
    
    private final WebClient webClient = WebClient.builder().build();
    
    private final String keycloakUrl = "http://localhost:8080";
    private final String myRealm = "Microservice-auth";
    private final String clientId = "microservice-auth";
    private final String clientSecret = "0vOHHbYQ4NurcblZKJZ3AKljv8RSjshx"; // Only if confidential client
    private final String adminUsername = "admin";
    private final String adminPassword = "admin"; // set your Keycloak admin user/pass
    
    
    // create user in keycloak 
    public Mono<Void> createUserInKeycloak(String email, String firstName, String lastName, String password){
        return getAccessToken()
                
                .flatMap(token -> {
                    System.out.println("this is inside the flat map ");
                    Map<String,Object> userPayload = Map.of(
                            "username",email,
                            "email",email,
                            "enabled",true,
                            "emailVerified",false,
                            "firstName",firstName,
                            "lastName", lastName,
                            "credentials",new Map[]{
                                    Map.of(
                                            "type","password",
                                            "value",password,
                                            "temporary",false
                                    )
                            },
                            "attributes", Map.of(
                                    "attribute_key","attribute_value"
                            )
                            
                    );
                    System.out.println("before call post() method");
                    return webClient.post()
                            .uri(keycloakUrl + "/admin/realms/" + myRealm + "/users")
                            .header("Authorization","Bearer "+token)
                            .bodyValue(userPayload)
                            .retrieve()
                            .toBodilessEntity()
                            .then();
                });
    }
   
    
    // get admin token from keycloak
    private Mono<String> getAccessToken(){
        System.out.println("this is access token method");
        return webClient.post()
                .uri("http://localhost:8080/realms/"+myRealm+"/protocol/openid-connect/token")
                .header("Content-Type","application/x-www-form-urlencoded")
                .bodyValue("grant_type=client_credentials" +
                        "&client_id="+ clientId +
                        "&client_secret=" + clientSecret +
                        "&username="+adminUsername+
                        "&password=" + adminPassword)
                .retrieve()
                .bodyToMono(Map.class)
                .map(response -> (String) response.get("access_token"));
//        String s = "eyJhbGciOiJSUzI1NiIsInR5cCIgOiAiSldUIiwia2lkIiA6ICJCMFBncFVyeWQtOXpIUjlNWTNhT0g5WnBwZVRjaE9RaUVmM3dOQXFCcnZNIn0.eyJleHAiOjE3NDY5NjA5NDMsImlhdCI6MTc0Njk2MDY0MywianRpIjoidHJydGNjOjYwM2ZhZTI1LTFmMDEtNGZjNS1iYmVkLWEwMjhhZjExYjJhOSIsImlzcyI6Imh0dHA6Ly9sb2NhbGhvc3Q6ODA4MC9yZWFsbXMvTWljcm9zZXJ2aWNlLWF1dGgiLCJhdWQiOiJhY2NvdW50Iiwic3ViIjoiZWJmNDA5MGUtZjlkZS00OWExLTk4NTAtNTE1ZDczNjZmYTYyIiwidHlwIjoiQmVhcmVyIiwiYXpwIjoibWljcm9zZXJ2aWNlLWF1dGgiLCJhY3IiOiIxIiwicmVhbG1fYWNjZXNzIjp7InJvbGVzIjpbIm9mZmxpbmVfYWNjZXNzIiwiZGVmYXVsdC1yb2xlcy1taWNyb3NlcnZpY2UtYXV0aCIsInVtYV9hdXRob3JpemF0aW9uIl19LCJyZXNvdXJjZV9hY2Nlc3MiOnsiYWNjb3VudCI6eyJyb2xlcyI6WyJtYW5hZ2UtYWNjb3VudCIsIm1hbmFnZS1hY2NvdW50LWxpbmtzIiwidmlldy1wcm9maWxlIl19fSwic2NvcGUiOiJlbWFpbCBwcm9maWxlIiwiZW1haWxfdmVyaWZpZWQiOmZhbHNlLCJjbGllbnRIb3N0IjoiMDowOjA6MDowOjA6MDoxIiwicHJlZmVycmVkX3VzZXJuYW1lIjoic2VydmljZS1hY2NvdW50LW1pY3Jvc2VydmljZS1hdXRoIiwiY2xpZW50QWRkcmVzcyI6IjA6MDowOjA6MDowOjA6MSIsImNsaWVudF9pZCI6Im1pY3Jvc2VydmljZS1hdXRoIn0.H_25bmbClfcoWVTNz5GkDNUNhGxmelEfHJnl-srnI-ei04t3ImGC_vbPsH6wQV9Tz3DYHcMRNagEU2ow9aHrw4GFdk_5ai3NUGMjkGSyxbAzPXrQHey9yCpbciGoPkIKdQjman8pQuCEHTgeI8DF1Qv9df5nkFh-uSC0mbwQS1e5Wx1QPOMUtDFK2s5JnwwMcq2c_3d3YBE8PAIYt9JnZi-su9jQ7m2tbs8NK_CwOrLiKn7lg0svobR8wOKEzuDIPiSN0R9ym-M9T4Y_EXeJ2SPMFdkQCUJ6-zeT0170eKmotExMQw3VMVcAMmlhYGpSOmiTHKJBMboZwYhoBeU80A";
//        return Mono.just(s);
    }
//    private Mono<String> getAccessToken() {
//        return webClient.post()
//                .uri(keycloakUrl + "/realms/Microservice-auth/protocol/openid-connect/token")
//                .header("Content-Type", "application/x-www-form-urlencoded")
//                .bodyValue("grant_type=password" +
//                        "&client_id=" + clientId +
//                        "&client_secret=" + clientSecret +
//                        "&username=" + adminUsername +
//                        "&password=" + adminPassword)
//                .retrieve()
//                .bodyToMono(Map.class)
//                .map(response -> (String) response.get("access_token")); // Correct token field
//    }

    public void saveToDb(UserDto userDto) {
        System.out.println(userDto);
    }
}
