package com.example.movieBookingApplication.jwt;

import com.example.movieBookingApplication.Repositories.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    @Autowired
    private JwtService jwtService;
    @Autowired
    private UserRepository userRepository;




    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        final String authHeader = request.getHeader("Authorization");
        final String jwtToken;
        final String username;

        if (authHeader==null || !authHeader.startsWith("Bearer")){
            filterChain.doFilter(request,response);
            return;
        }
        //Extract jwtToken from header
        jwtToken=authHeader.substring(7);
        username= jwtService.extractUsername(jwtToken);
        //check if we have no authentication exist yet
        if (username!=null && SecurityContextHolder.getContext().getAuthentication()==null){
            var userDetails =userRepository.findByUsername(username).orElseThrow(()->new RuntimeException("User not found "));
            if (jwtService.isTokenValid(jwtToken,userDetails)){
                //create the authentication with the roles
                List<SimpleGrantedAuthority>authorities=userDetails.getRoles().stream()
                        .map(SimpleGrantedAuthority::new).collect(Collectors.toList());
                UsernamePasswordAuthenticationToken authToken =new UsernamePasswordAuthenticationToken(userDetails,null,authorities);
                //set authentication details
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                //update the security context with authentication
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }
        filterChain.doFilter(request,response);
    }
}
