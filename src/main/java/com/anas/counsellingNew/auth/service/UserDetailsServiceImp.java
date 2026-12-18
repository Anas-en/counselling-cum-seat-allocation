package com.anas.counsellingNew.auth.service;

import com.anas.counsellingNew.auth.repository.UserRepo;
import com.sun.security.auth.UserPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImp implements UserDetailsService {

    @Autowired
    private UserRepo userRepo       ;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {


        if(email == null || email.isBlank()){
            throw new UsernameNotFoundException("Email is Required");
        }

        UserPrinciple user = userRepo.findByEmailIgnoreCase(email.trim())
                .map(UserPrinciple::new)
                .orElseThrow(()-> new UsernameNotFoundException("No Account with this Email"+email.trim()));

        return user;
    }
}
