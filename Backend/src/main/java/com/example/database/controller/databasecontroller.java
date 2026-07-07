package com.example.database.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.database.entity.databaseEntity;
import com.example.database.services.databaseservices;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
public class databasecontroller {
    @Autowired
    databaseservices dataSer;
    @PostMapping("/get/postdata")
    public databaseEntity saveData(@Valid @RequestBody databaseEntity data){
        return dataSer.saveData(data);
    }
    @GetMapping("/getdata/{id}")
    public databaseEntity getUser(@PathVariable int id)
    {
        return dataSer.getUserDetails(id);
    }
    @GetMapping("/get")
    public List<databaseEntity> getData() {
        return dataSer.getAllData();
        
    }
    @GetMapping("/get/{id}")
    public ResponseEntity<?>  getUserData(@PathVariable int id){
        try{
            databaseEntity getData=dataSer.getUserDetails(id);
            return ResponseEntity.ok(getData);

        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not Found");
        }
    }
    @PutMapping("/get/{id}")
    public databaseEntity updateData(@PathVariable int id,@RequestBody databaseEntity data ){
        return dataSer.updateDatabase(id,data);
    }
     @DeleteMapping("/get/{id}")
    public ResponseEntity<?>  getDeleteData(@PathVariable int id){
        try{
            databaseEntity getData=dataSer.getDelete(id);
            return ResponseEntity.status(HttpStatus.OK).body(getData);

        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not Found");
        }
    }
    @GetMapping("/school")
    public String school(){
        return "Red Shirt";

    }
     @GetMapping("/red")
    public String red(){
        return "Red";
    }
    @GetMapping("/it/dev")
    public String it(){
        return "Madhu";
    }
    @GetMapping("/csrf")
    public CsrfToken csrf(CsrfToken token){
        return token;
    }
    @PostMapping("/get/gmail")
    public String generateTokens(@RequestParam("mail") String gmail){
        return dataSer.generateToken(gmail);
    }
    
    }
   
    
    

