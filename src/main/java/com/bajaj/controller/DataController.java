package com.bajaj.controller;

import com.bajaj.dto.RequestDto;
import com.bajaj.dto.ResponseDto;
import com.bajaj.service.DataProcessingService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
@Slf4j
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class DataController {

    @Autowired
    private DataProcessingService dataProcessingService;

    @PostMapping("/bfhl")
    public ResponseEntity<ResponseDto> processBfhl(@Valid @RequestBody RequestDto requestDto) {
        log.info("Received request: {}", requestDto);
        
        try {
            ResponseDto response = dataProcessingService.processData(requestDto);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error processing request", e);
            ResponseDto errorResponse = ResponseDto.builder()
                    .isSuccess(false)
                    .build();
            return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/bfhl")
    public ResponseEntity<String> getBfhl() {
        return new ResponseEntity<>("Welcome to Bajaj Qualifier API. Use POST /bfhl", HttpStatus.OK);
    }
}
