package com.manh.controller;


import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/google/gcs/keycloak/poc")
public class GCSBucketFileServerController {

    Logger logger = LoggerFactory.getLogger("GCSBucketFileServerController");

    public static String GCS_STORAGE_BUCKET = "storage.googleapis.com/html_pages_lila";

    @GetMapping("/login")
    public String index(Model model){
        logger.info("Inside Login");
        return "login";
    }

    @GetMapping("/")
    public String logged_in(Authentication authentication, HttpServletRequest request, Model model) {
        logger.info(" authentication.getName() : " + authentication.getName());
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        logger.info("User has authorities: " + userDetails.getAuthorities());
        Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();

        List<GrantedAuthority> listAuthorities = new ArrayList<GrantedAuthority>();
        listAuthorities.addAll(authorities);

        StringBuffer url = request.getRequestURL();
        String uri = request.getRequestURI();
        logger.info("Host uri: " + uri);
        logger.info("Host url: " + url);

        int idx = (((uri != null) && (uri.length() > 0)) ? url.indexOf(uri) : url.length());
        String host = url.substring(0, idx); //base url
        idx = host.indexOf("://");
        if(idx > 0) {
            host = host.substring(idx); //remove scheme if present
            logger.info("Host: " + host);
        }

        for (GrantedAuthority authrity : listAuthorities){
            logger.info("Authority: " + authrity.getAuthority());
        }
        model.addAttribute("username", authentication.getName());

        return "logged_in";

        /*
        127.0.0.1 supplychain.developer.manh.com
        127.0.0.1 omni.developer.manh.com
        127.0.0.1 scale.developer.manh.com
        */
    }



    @GetMapping("/gcs_jwt1")
    public ModelAndView serveGCSBucketFil() {
        return new ModelAndView("redirect:" + "https://"+ GCS_STORAGE_BUCKET +"/gcs_jwt.html");
    }

    @GetMapping("/gcs_jwt")
    public String serveGCSBucketFile(Authentication authentication, HttpServletRequest request, Model model) {
        logger.info("baseURL : " + "https://" + GCS_STORAGE_BUCKET + "/gcs_jwt.html");
        model.addAttribute("baseUrl","https://" + GCS_STORAGE_BUCKET + "/gcs_jwt.html");

        StringBuffer url = request.getRequestURL();
        String uri = request.getRequestURI();
        logger.info("Host uri: " + uri);
        logger.info("Host url: " + url);


        OAuth2AuthenticationToken oauth2Auth = (OAuth2AuthenticationToken) authentication;
        String idToken = ((DefaultOidcUser) oauth2Auth.getPrincipal()).getIdToken().getTokenValue();

        logger.info("ID Token : " + idToken);
        int idx = (((uri != null) && (uri.length() > 0)) ? url.indexOf(uri) : url.length());
        String host = url.substring(0, idx); //base url
        idx = host.indexOf("://");
        if(idx > 0) {
            host = host.substring(idx+3); //remove scheme if present
            String onlyHost = host.substring(0, host.indexOf(":"));
            logger.info("Host : " + host);
            logger.info("Host : " + onlyHost);
        }

        logger.info(" authentication.getName() : " + authentication.getName());
        DefaultOidcUser userDetails = (DefaultOidcUser) authentication.getPrincipal();
        logger.info("User has authorities: " + userDetails.getAuthorities());

        Map<String, Object> claims = userDetails.getClaims();
        logger.info("Claims: ");
        for (Map.Entry<String, Object> entry : claims.entrySet()) {
            logger.info(entry.getKey() + ":" + entry.getValue());
        }

//        AccessToken.Access access = accessToken.getRealmAccess();
//        Set<String> roles = access.getRoles();

        String roleList = userDetails.getAttribute("role_list");
        logger.info("roleList: " + roleList);
        Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();

        List<GrantedAuthority> listAuthorities = new ArrayList<GrantedAuthority>();
        listAuthorities.addAll(authorities);

        for (GrantedAuthority authority : listAuthorities){
            logger.info("Authority: " + authority.getAuthority());
        }
        model.addAttribute("username", authentication.getName());

        //return new ModelAndView("redirect:" + "https://storage.googleapis.com/html_pages_lila/gcs_jwt.html");
        return "gcs_file";
    }

    @GetMapping("/logout")
    public String logout(HttpServletRequest request) throws Exception {
        request.logout();
        return "redirect:/";
    }

    @GetMapping("/header")
    public String header() {
        return "header";
    }

    @GetMapping("/oauth2")
    public String OAuth2() {
        return "oauth2-intro";
    }

    @GetMapping("/spring-security")
    public String SpringSecurity() {
        return "spring-security";
    }

    @GetMapping("/jwt")
    public String jwt() {
        return "jwt";
    }

    @GetMapping("/keycloak")
    public String keycloak() {
        return "keycloak";
    }

    @GetMapping("/oidc")
    public String oidc() {
        return "oidc";
    }
    @GetMapping("/asymmetric-encryption")
    public String asymmetricEncryption() {
        return "asymmetric-encryption";
    }

    @GetMapping("/keycloak-multi-idp")
    public String keyCloakMultiIdP() {
        return "keycloak-multi-idp";
    }

    @GetMapping("/owasp-top-ten")
    public String owaspTopTen() {
        return "owasp-top-ten";
    }

    @GetMapping("/spring-boot")
    public String SpringBoot() {
        return "spring-boot";
    }

    @GetMapping("/spring-di")
    public String SpringBootDI() {
        return "spring-di";
    }

    @GetMapping("/aop")
    public String aop() {
        return "aop";
    }

    @GetMapping("/elastic")
    public String elastic() {
        return "elastic";
    }

    @GetMapping("/prometheus")
    public String prometheus() {
        return "prometheus";
    }

    @GetMapping("/actuator-docs")
    public String actuator() {
        return "actuator-docs";
    }

    @GetMapping("/springsec-architecture")
    public String springSecurityArch() {
        return "springsec-architecture";
    }

    @GetMapping("/interface-driven-programming")
    public String interfaceDrivenProgramming() {
        return "interface-driven-programming";
    }

    @GetMapping("/spring-data-jpa")
    public String springDataJpa() {
        return "spring-data-jpa";
    }

    @GetMapping("/spring-event")
    public String springEvent() {
        return "spring-event";
    }
}
