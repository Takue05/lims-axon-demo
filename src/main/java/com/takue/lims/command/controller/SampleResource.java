package com.takue.lims.command.controller;


import com.takue.lims.command.dto.NewSampleDTO;
import com.takue.lims.command.service.SampleCommandService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/sample")
public class SampleResource {
    private final SampleCommandService sampleCommandService;

    public SampleResource(SampleCommandService sampleCommandService) {
        this.sampleCommandService = sampleCommandService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerNewSample(@RequestBody NewSampleDTO dto){
        try{
            CompletableFuture<UUID> response = sampleCommandService.registerNewSample(dto);
            UUID result = response.get();  // blocks, waits for Axon command
            return new ResponseEntity<>(result, HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();  // print full stacktrace
            return new ResponseEntity<>("Error registering sample: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }



}
