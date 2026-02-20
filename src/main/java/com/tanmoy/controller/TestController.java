package com.tanmoy.controller;

import java.util.Random;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
public class TestController {

 
    @GetMapping("/get")
    @CircuitBreaker(name = "backupresponse", fallbackMethod = "getBackupResponse")
    public String getResponse() {
    	System.out.println("Main method called !! time= "+System.currentTimeMillis());
        Random r=new Random();
        int p=r.nextInt(10);
        if(p<20) {
        	int i=10/0;
        }
        return "Main Response";
    }

    public String getBackupResponse(Exception e) {
    	System.out.println("Backup method called!! time= "+System.currentTimeMillis());
        return "Backup Response";
    }
}