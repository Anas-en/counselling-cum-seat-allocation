package com.anas.counsellingNew.student.service;


import com.anas.counsellingNew.auth.dto.RegisterUserDto;
import com.anas.counsellingNew.auth.entity.User;
import com.anas.counsellingNew.auth.repository.UserRepo;
import com.anas.counsellingNew.auth.service.CurrentUserService;
import com.anas.counsellingNew.auth.service.UserPrinciple;
import com.anas.counsellingNew.common.Exception.EmailAlreadyExistsException;
import com.anas.counsellingNew.common.enums.UserRole;
import com.anas.counsellingNew.common.enums.UserStatus;
import com.anas.counsellingNew.student.dto.PersonalDetailsDto;
import com.anas.counsellingNew.student.dto.PersonalDetailsRes;
import com.anas.counsellingNew.student.dto.RegisteredStudentRes;
import com.anas.counsellingNew.student.entity.Student;
import com.anas.counsellingNew.student.mapper.StudentMapper;
import com.anas.counsellingNew.student.repository.StudentRepo;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.Year;
import java.time.ZoneOffset;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class StudentService {

//    @Autowired
//    private final StudentMapper studentMapper;
    @Autowired
    private StudentRepo studentRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private CurrentUserService currentUserService;

    @Transactional
    public RegisteredStudentRes registerStudent(@Valid @NonNull RegisterUserDto userDto) {
        String email = userDto.email().trim().toLowerCase(Locale.ROOT);

        if (userRepo.existsByEmailIgnoreCase(email)) {
            throw new EmailAlreadyExistsException(email);
        }

        Student student = new Student();
        student.setName(userDto.name());
        student.setEmail(userDto.email());
        student.setPassword(passwordEncoder.encode(userDto.password()));
        student.setPhoneNo(userDto.phoneNo());
        student.setRole(UserRole.STUDENT);
        student.setStatus(UserStatus.ACTIVE);


        Student saved =  studentRepo.save(student);


        student.setRegistrationNo(formatRegistrationNo(student.getId(),student.getCreatedAt()));

        return RegisteredStudentRes.from(saved);

    }

    private String formatRegistrationNo(Long id, Instant createdAt) {
        int year = createdAt == null ? Year.now().getValue()
                : createdAt.atZone(ZoneOffset.UTC).getYear();
        return "JMI-%d-%05d".formatted(year, id);   // CNS-2026-00042
    }



    @Transactional
    public PersonalDetailsRes addPersonalDetails(PersonalDetailsDto dto) {

        UserPrinciple userPrinciple = currentUserService.getCurrentUser();
        Student student = studentRepo.findById(userPrinciple.getId()).orElseThrow(()->new UsernameNotFoundException("Student not found"));

        PersonalDetailsDto.updateStudent(student,dto);
        //studentMapper.updateStudentPersonal(dto, student);

        Student saved = studentRepo.save(student);

        return PersonalDetailsRes.from(student);

    }
}
