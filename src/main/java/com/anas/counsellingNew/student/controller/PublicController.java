package com.anas.counsellingNew.student.controller;


import com.anas.counsellingNew.auth.dto.RegisterUserDto;
import com.anas.counsellingNew.common.Response.ApiResponse;
import com.anas.counsellingNew.student.dto.RegisteredStudentRes;
import com.anas.counsellingNew.student.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class PublicController {
    @Autowired
    private StudentService studentService;

    @PostMapping("/register")
    public ResponseEntity<?> registerStudent(@Valid @RequestBody RegisterUserDto userDto){

        try{
            RegisteredStudentRes response =  studentService.registerStudent(userDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true,"Registered Success",response));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_MODIFIED).body(new ApiResponse<>(false,"Not registered",null));
        }

    }
}
