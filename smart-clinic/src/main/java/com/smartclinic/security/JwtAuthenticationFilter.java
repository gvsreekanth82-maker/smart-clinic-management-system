package com.smartclinic.security;


import com.smartclinic.service.TokenService;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

import lombok.RequiredArgsConstructor;


import org.springframework.security.authentication.*;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.stereotype.Component;

import org.springframework.web.filter.OncePerRequestFilter;


import java.io.IOException;



@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter
        extends OncePerRequestFilter {


    private final TokenService tokenService;



    @Override
    protected void doFilterInternal(

            HttpServletRequest request,

            HttpServletResponse response,

            FilterChain filterChain)

            throws ServletException, IOException {



        String header =
                request.getHeader("Authorization");



        if(header != null &&
                header.startsWith("Bearer ")) {


            String token =
                    header.substring(7);



            if(tokenService.validateToken(token)){


                UsernamePasswordAuthenticationToken auth =

                        new UsernamePasswordAuthenticationToken(

                                tokenService.extractEmail(token),

                                null,

                                null);



                SecurityContextHolder

                        .getContext()

                        .setAuthentication(auth);

            }

        }


        filterChain.doFilter(
                request,
                response);

    }

}