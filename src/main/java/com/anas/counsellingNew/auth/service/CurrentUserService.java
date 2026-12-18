package com.anas.counsellingNew.auth.service;


import com.anas.counsellingNew.student.entity.Student;
import com.anas.counsellingNew.student.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CurrentUserService {

    public UserPrinciple getCurrentUser(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if(auth == null || ! auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken){
            throw new IllegalStateException("No Authenticated user Found");
        }

        return (UserPrinciple) auth.getPrincipal();

    }
}
