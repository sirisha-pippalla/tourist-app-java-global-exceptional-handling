package com.telusko.controller;

import com.telusko.entity.Tourist;
import com.telusko.service.ITouristService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tourist")
@Tag(name="Tourist controller", description = "APIs for managing tourists")
public class TouristController {

    @Autowired
    private ITouristService service;


    @PostMapping("/register")
    @Operation(summary = "Register a new tourist", description = "Add a new tourist to the system")
    public ResponseEntity<String> registerTourist(@RequestBody Tourist tourist){
        String  reponse=service.addTourist(tourist);
        return new ResponseEntity<String>(reponse, HttpStatus.CREATED);
    }


    @PatchMapping("/updateBudget/{id}/{budget}")
    @Operation(summary = "update tourist budget", description = "Update the budget of a tourist based on their ID")
    public ResponseEntity<String>updateTouristBudget(@PathVariable("id") Integer id, @PathVariable("budget") Double budget){

            String res = service.updateTourist(id, budget);
            return new ResponseEntity<String>(res, HttpStatus.CREATED);

    }

    @PutMapping("/updateTourist")
    @Operation(summary = "Update tourist information", description = "Update the information of tourist")
    public ResponseEntity<String>updateTouristInfo(@RequestBody Tourist tourist){

           String res =  service.updateTourist(tourist);
           return new ResponseEntity<String>(res, HttpStatus.CREATED);



    }


    @DeleteMapping("/deleteTourist/{id}")
    @Operation(summary = "Delete a tourist", description = "Delete a tourist from the system based on ID")
    public ResponseEntity<String> deleteTourist(@PathVariable("id") Integer id){

            String res = service.deleteTourist(id);
            return new ResponseEntity<String>(res, HttpStatus.OK);


    }


    @GetMapping("/getTourist/{id}")
    @Operation(summary = "Get a tourist by id", description = "Retrieve a tourist with ID")
    public ResponseEntity<?>getTourist(@PathVariable("id") Integer id){

           Tourist tourist =  service.getTourist(id);
           return new ResponseEntity<>(tourist, HttpStatus.OK);


    }

    @GetMapping("/getAllTourists")
    @Operation(summary = "Get all tourists", description = "Retrieves a list of all tourists in the system")
    public ResponseEntity<?>getAllTourists(){

            return new ResponseEntity<>(service.getAllTourists(), HttpStatus.OK);

    }
}
