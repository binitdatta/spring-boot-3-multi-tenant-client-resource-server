package com.manh.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.jwt.JwtDecoders;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationProvider;
import org.springframework.security.oauth2.server.resource.authentication.JwtIssuerAuthenticationManagerResolver;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
public class ResourceServerSecurityConfig {

    private final KeycloakLogoutHandler keycloakLogoutHandler;

    public ResourceServerSecurityConfig(KeycloakLogoutHandler keycloakLogoutHandler) {
        this.keycloakLogoutHandler = keycloakLogoutHandler;
    }

//    @Bean
//    public AuthenticationSuccessHandler myAuthenticationSuccessHandler(){
//        return new CustomLoginSucessHandler();
//    }

    @Bean
    public AuthenticationSuccessHandler mySavedRequestAuthenticationSuccessHandler(){
        return new CustomSavedRequestLoginSucessHandler();
    }
// https://betweendata.io/posts/secure-spring-rest-api-using-keycloak/
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

//        DelegatingJwtGrantedAuthoritiesConverter authoritiesConverter =
//                // Using the delegating converter multiple converters can be combined
//                new DelegatingJwtGrantedAuthoritiesConverter(
//                        // First add the default converter
//                        new JwtGrantedAuthoritiesConverter(),
//                        // Second add our custom Keycloak specific converter
//                        new KeycloakJwtRolesConverter());

//        JwtAuthenticationConverter jwtAuthenticationConverter = new JwtAuthenticationConverter();
//        jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(new KeycloakJwtRolesConverter()); // delega
//
//        http.
        Map<String, AuthenticationManager> authenticationManagers = new HashMap<>();
        JwtIssuerAuthenticationManagerResolver authenticationManagerResolver = new JwtIssuerAuthenticationManagerResolver(authenticationManagers::get);

        List<String> issuers = new ArrayList<>();
        issuers.add("http://0.0.0.0:8080/realms/multitannt-realm-1");
        issuers.add("http://0.0.0.0:8080/realms/multitannt-realm-2");
        issuers.stream().forEach(issuer -> addManager(authenticationManagers, issuer));

        //return
                http
//                .authorizeHttpRequests(auth -> auth
//                        .anyRequest().authenticated())
                .oauth2ResourceServer(oauth2 -> oauth2
                        .authenticationManagerResolver(authenticationManagerResolver))
                .oauth2Login(oauth2 -> oauth2.loginPage("/login"))
                 //.successHandler(mySavedRequestAuthenticationSuccessHandler())) // Did this to customize the bad looking static page
                .oauth2Client(withDefaults())
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/login", "/logout", "/mainlayout.html", "/actuator/**", "/actuator-docs", "fragments/**", "/spring-security", "/header", "/security", "/oidc", "/jwt","/keycloak", "/asymmetric-encryption",
                                "/asymmetric-encryption", "/spring-di","/aop", "/spring-event","/spring-data-jpa",
                                "/interface-driven-programming","/springsec-architecture", "/actuator", "/prometheus", "/elastic","/keycloak-multi-idp", "/owasp-top-ten", "/spring-boot", "/spring-boot", "/error", "/resources/**", "/css/**","/js/**", "/img/**", "/assets/**")
                        .permitAll()
                        .anyRequest().authenticated());

                // "/gcs_rollback", "/gcs_bucket"

        http.logout()
                .addLogoutHandler(keycloakLogoutHandler)
                .logoutSuccessUrl("/");
              return   http.build();
    }

    private void addManager(Map<String, AuthenticationManager> authenticationManagers, String issuer) {
        JwtAuthenticationProvider authenticationProvider = new JwtAuthenticationProvider
                (JwtDecoders.fromIssuerLocation(issuer));
        authenticationManagers.put(issuer, authenticationProvider::authenticate);
    }
}
