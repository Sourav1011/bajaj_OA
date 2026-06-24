package com.bajaj.controller;

import com.bajaj.dto.RequestDto;
import com.bajaj.dto.ResponseDto;
import com.bajaj.service.DataProcessingService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class DataControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private DataProcessingService dataProcessingService;

    @Test
    public void testPostBfhlSuccess() throws Exception {
        RequestDto requestDto = new RequestDto(Arrays.asList("a", "1", "334", "4", "R", "$"));
        
        ResponseDto mockResponse = ResponseDto.builder()
                .isSuccess(true)
                .userId("john_doe_17091999")
                .email("john@xyz.com")
                .rollNumber("ABCD123")
                .oddNumbers(Arrays.asList("1"))
                .evenNumbers(Arrays.asList("334", "4"))
                .alphabets(Arrays.asList("A", "R"))
                .specialCharacters(Arrays.asList("$"))
                .sum("339")
                .concatString("Ra")
                .build();

        when(dataProcessingService.processData(any(RequestDto.class))).thenReturn(mockResponse);

        mockMvc.perform(post("/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_success").value(true))
                .andExpect(jsonPath("$.user_id").value("john_doe_17091999"))
                .andExpect(jsonPath("$.email").value("john@xyz.com"))
                .andExpect(jsonPath("$.roll_number").value("ABCD123"))
                .andExpect(jsonPath("$.sum").value("339"))
                .andExpect(jsonPath("$.concat_string").value("Ra"));
    }

    @Test
    public void testPostBfhlWithEmptyData() throws Exception {
        RequestDto requestDto = new RequestDto(Arrays.asList());
        
        ResponseDto mockResponse = ResponseDto.builder()
                .isSuccess(true)
                .userId("john_doe_17091999")
                .email("john@xyz.com")
                .rollNumber("ABCD123")
                .oddNumbers(Arrays.asList())
                .evenNumbers(Arrays.asList())
                .alphabets(Arrays.asList())
                .specialCharacters(Arrays.asList())
                .sum("0")
                .concatString("")
                .build();

        when(dataProcessingService.processData(any(RequestDto.class))).thenReturn(mockResponse);

        mockMvc.perform(post("/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_success").value(true))
                .andExpect(jsonPath("$.sum").value("0"));
    }

    @Test
    public void testGetBfhl() throws Exception {
        mockMvc.perform(get("/bfhl"))
                .andExpect(status().isOk())
                .andExpect(content().string("Welcome to Bajaj Qualifier API. Use POST /bfhl"));
    }

    @Test
    public void testPostBfhlWithNullData() throws Exception {
        String requestJson = "{\"data\": null}";

        mockMvc.perform(post("/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void testPostBfhlWithInvalidJson() throws Exception {
        mockMvc.perform(post("/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{invalid json}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void testPostBfhlComplexData() throws Exception {
        RequestDto requestDto = new RequestDto(Arrays.asList("2", "a", "y", "4", "&", "-", "*", "5", "92", "b"));
        
        ResponseDto mockResponse = ResponseDto.builder()
                .isSuccess(true)
                .userId("john_doe_17091999")
                .email("john@xyz.com")
                .rollNumber("ABCD123")
                .oddNumbers(Arrays.asList("5"))
                .evenNumbers(Arrays.asList("2", "4", "92"))
                .alphabets(Arrays.asList("A", "Y", "B"))
                .specialCharacters(Arrays.asList("&", "-", "*"))
                .sum("103")
                .concatString("ByA")
                .build();

        when(dataProcessingService.processData(any(RequestDto.class))).thenReturn(mockResponse);

        mockMvc.perform(post("/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.odd_numbers[0]").value("5"))
                .andExpect(jsonPath("$.even_numbers.length()").value(3))
                .andExpect(jsonPath("$.concat_string").value("ByA"));
    }
}
