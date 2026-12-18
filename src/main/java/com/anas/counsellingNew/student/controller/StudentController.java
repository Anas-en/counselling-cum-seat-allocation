package com.anas.counsellingNew.student.controller;



import com.anas.counsellingNew.common.Response.ApiResponse;
import com.anas.counsellingNew.common.Response.ErrorResponse;
import com.anas.counsellingNew.student.dto.PersonalDetailsDto;
import com.anas.counsellingNew.student.dto.PersonalDetailsRes;
import com.anas.counsellingNew.student.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping("/check")
    public String check(){
         return "Ok working";
    }


    @PreAuthorize("hasRole('STUDENT')")
    @PostMapping("/update-personal")
    public ResponseEntity<?> addPersonalDetails(@Valid @RequestBody PersonalDetailsDto dto){

        try{
            PersonalDetailsRes response = studentService.addPersonalDetails(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true,"Personal Details Added Success",response));
        } catch (UsernameNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse(false,"Username Not found"+e));
        } catch (IllegalStateException e) {
            return  ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ErrorResponse(false,"unauthorized , login with correct Creadentials "+e));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ErrorResponse(false , "Internal Server "+e));
        }
    }
}
