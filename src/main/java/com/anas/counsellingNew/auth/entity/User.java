package com.anas.counsellingNew.auth.entity;

import com.anas.counsellingNew.common.entity.BaseEntity;
import com.anas.counsellingNew.common.enums.UserRole;
import com.anas.counsellingNew.common.enums.UserStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="users")
@Getter
@Setter
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class User extends BaseEntity{

    @Column(nullable = false , unique = true)
    private String email;
    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String phoneNo;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserStatus status;

}
