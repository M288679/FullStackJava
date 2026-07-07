package com.example.database.services;

import java.util.Date;
import java.util.List;
import java.security.Key;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.database.entity.databaseEntity;
import com.example.database.exception.databaseNotFound;
import com.example.database.repository.databaserepository;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class databaseservices {
  
    @Autowired
    databaserepository dataRepo;
    @Autowired
    public PasswordEncoder passwordEncode;

    public databaseEntity saveData(databaseEntity data){
        String BCrytPass=passwordEncode.encode(data.getPassword());
        data.setPassword(BCrytPass);

        return dataRepo.save(data);
    }
    public List<databaseEntity> getAllData(){
        return dataRepo.findAll();
    }
    public databaseEntity getUserDetails(int id){
        return dataRepo.findById(id).orElseThrow(()-> 
        ne  @Value("${jwt.secret}")
    private String secret;
    @Value("${jwt.exp}")
    private long exp;w databaseNotFound("database not found"));
    }
    public databaseEntity updateDatabase(int id,databaseEntity data){
        databaseEntity viewData=dataRepo.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"User not Found"));
        viewData.setId(data.getId());
        viewData.setName(data.getName());
        viewData.setDepartment(data.getDepartment());
        viewData.setAge(data.getAge());
        viewData.setCgpa(data.getCgpa());
        viewData.setGender(data.getGender());
        return dataRepo.save(viewData);

    }
    public databaseEntity getDelete(int id){
        databaseEntity data=dataRepo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));
        dataRepo.delete(data);
        return data;
        
    }

    public String generateToken(String email){
        return Jwts.builder()
                   .subject(email)
                   .issuedAt(new Date(System.currentTimeMillis()+exp))
                   .signWith(getKeys())
                   .compact();
    }
    private Key getKeys(){
        return Keys.hmacShaKeyFor(secret.getBytes());

    }
    }
 
    

