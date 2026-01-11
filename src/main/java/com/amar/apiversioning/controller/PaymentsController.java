package com.amar.apiversioning.controller;

import com.amar.apiversioning.dtos.PayResponseV1;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
public class PaymentsController {



    @GetMapping(value = "/{version}", version = "1")
    public PayResponseV1 requestPaymentPathBased(){

        return new PayResponseV1(150F, "INR", "UPI", "PATH BASED");

    }

//    @GetMapping(version = "1")
//    public PayResponseV1 requestPaymentHeadBased(){
//
//        return new PayResponseV1(150F, "INR", "UPI", "HEADER BASED");
//
//    }
//
//    @GetMapping( params = "version-1")
//    public PayResponseV1 requestPaymentParamBased(){
//
//        return new PayResponseV1(150F, "INR", "UPI", "HEADER BASED");
//
//    }

}
