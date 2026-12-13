package com.codewithlei.vendora.security;

import com.codewithlei.vendora.users.UserEntity;
import com.codewithlei.vendora.users.UserRepository;
import com.codewithlei.vendora.users.enums.Role;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import java.io.IOException;

@Component
public class OAuthHandler implements AuthenticationSuccessHandler {

    private final UserRepository userRepository;
    private final String defaultPfp;
    private final String frontendUrl;
    private final JwtAuthService jwtAuthService;

    public OAuthHandler(UserRepository userRepository, @Value("${app.default.pfp}") String defaultPfp,
                        @Value("${app.frontend.url}")  String frontendUrl , JwtAuthService jwtAuthService){
        this.userRepository = userRepository;
        this.defaultPfp = defaultPfp;
        this.frontendUrl = frontendUrl;
        this.jwtAuthService = jwtAuthService;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                 Authentication authentication) throws IOException, ServletException{
        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
        String email = oAuth2User.getAttribute("email");
        String firstname = oAuth2User.getAttribute("given_name");
        String lastname = oAuth2User.getAttribute("family_name");

        UserEntity user = userRepository.findByEmail(email)
                .orElseGet(() -> {
                    UserEntity newUser = UserEntity.builder()
                            .pfpUrl(defaultPfp)
                            .email(email)
                            .firstname(firstname)
                            .lastname(lastname)
                            .password("")
                            .isOAuthAccount(true)
                            .role(Role.CUSTOMER)
                            .build();
                    return userRepository.save(newUser);
                });

        String token = jwtAuthService.generateToken(user.getEmail() , user.getRole().name());
        response.sendRedirect(frontendUrl + "oauth/callback?token=" + token);
    }
}
