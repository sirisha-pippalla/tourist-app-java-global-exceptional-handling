package com.telusko.controller;

import com.telusko.entity.Tourist;
import com.telusko.service.ITouristService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tourist")
public class TouristController {

    @Autowired
    private ITouristService service;


    @PostMapping("/register")
    public ResponseEntity<String> registerTourist(@RequestBody Tourist tourist){
        String  reponse=service.addTourist(tourist);
        return new ResponseEntity<String>(reponse, HttpStatus.CREATED);
    }


    @PatchMapping("/updateBudget/{id}/{budget}")
    public ResponseEntity<String>updateTouristBudget(@PathVariable("id") Integer id, @PathVariable("budget") Double budget){

            String res = service.updateTourist(id, budget);
            return new ResponseEntity<String>(res, HttpStatus.CREATED);

    }

    @PutMapping("/updateTourist")
    public ResponseEntity<String>updateTouristInfo(@RequestBody Tourist tourist){

           String res =  service.updateTourist(tourist);
           return new ResponseEntity<String>(res, HttpStatus.CREATED);



    }

    @DeleteMapping("/deleteTourist/{id}")
    public ResponseEntity<String> deleteTourist(@PathVariable("id") Integer id){

            String res = service.deleteTourist(id);
            return new ResponseEntity<String>(res, HttpStatus.OK);


    }

    @GetMapping("/getTourist/{id}")
    public ResponseEntity<?>getTourist(@PathVariable("id") Integer id){

           Tourist tourist =  service.getTourist(id);
           return new ResponseEntity<>(tourist, HttpStatus.OK);


    }

    @GetMapping("/getAllTourists")
    public ResponseEntity<?>getAllTourists(){

            return new ResponseEntity<>(service.getAllTourists(), HttpStatus.OK);

    }
}
