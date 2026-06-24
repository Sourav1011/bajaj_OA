package com.bajaj.service;

import com.bajaj.dto.RequestDto;
import com.bajaj.dto.ResponseDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class DataProcessingServiceTest {

    @Autowired
    private DataProcessingService dataProcessingService;

    private RequestDto requestDto;

    @BeforeEach
    public void setUp() {
        requestDto = new RequestDto();
    }

    @Test
    public void testExampleA() {
        // Example A: ["a", "1", "334", "4", "R", "$"]
        requestDto.setData(Arrays.asList("a", "1", "334", "4", "R", "$"));
        
        ResponseDto response = dataProcessingService.processData(requestDto);
        
        assertTrue(response.isSuccess());
        assertEquals("john_doe_17091999", response.getUserId());
        assertEquals("john@xyz.com", response.getEmail());
        assertEquals("ABCD123", response.getRollNumber());
        
        // Check odd numbers
        assertEquals(1, response.getOddNumbers().size());
        assertTrue(response.getOddNumbers().contains("1"));
        
        // Check even numbers
        assertEquals(2, response.getEvenNumbers().size());
        assertTrue(response.getEvenNumbers().contains("334"));
        assertTrue(response.getEvenNumbers().contains("4"));
        
        // Check alphabets
        assertEquals(2, response.getAlphabets().size());
        assertTrue(response.getAlphabets().contains("A"));
        assertTrue(response.getAlphabets().contains("R"));
        
        // Check special characters
        assertEquals(1, response.getSpecialCharacters().size());
        assertTrue(response.getSpecialCharacters().contains("$"));
        
        // Check sum
        assertEquals("339", response.getSum());
        
        // Check concat string
        assertEquals("Ra", response.getConcatString());
    }

    @Test
    public void testExampleB() {
        // Example B: ["2", "a", "y", "4", "&", "-", "*", "5", "92", "b"]
        requestDto.setData(Arrays.asList("2", "a", "y", "4", "&", "-", "*", "5", "92", "b"));
        
        ResponseDto response = dataProcessingService.processData(requestDto);
        
        assertTrue(response.isSuccess());
        
        // Check odd numbers
        assertEquals(1, response.getOddNumbers().size());
        assertTrue(response.getOddNumbers().contains("5"));
        
        // Check even numbers
        assertEquals(3, response.getEvenNumbers().size());
        assertTrue(response.getEvenNumbers().contains("2"));
        assertTrue(response.getEvenNumbers().contains("4"));
        assertTrue(response.getEvenNumbers().contains("92"));
        
        // Check alphabets
        assertEquals(3, response.getAlphabets().size());
        assertTrue(response.getAlphabets().contains("A"));
        assertTrue(response.getAlphabets().contains("Y"));
        assertTrue(response.getAlphabets().contains("B"));
        
        // Check special characters
        assertEquals(3, response.getSpecialCharacters().size());
        assertTrue(response.getSpecialCharacters().contains("&"));
        assertTrue(response.getSpecialCharacters().contains("-"));
        assertTrue(response.getSpecialCharacters().contains("*"));
        
        // Check sum
        assertEquals("103", response.getSum());
        
        // Check concat string
        assertEquals("ByA", response.getConcatString());
    }

    @Test
    public void testExampleC() {
        // Example C: ["A", "ABCD", "DOE"]
        requestDto.setData(Arrays.asList("A", "ABCD", "DOE"));
        
        ResponseDto response = dataProcessingService.processData(requestDto);
        
        assertTrue(response.isSuccess());
        
        // Check odd numbers
        assertTrue(response.getOddNumbers().isEmpty());
        
        // Check even numbers
        assertTrue(response.getEvenNumbers().isEmpty());
        
        // Check alphabets
        assertEquals(8, response.getAlphabets().size());
        assertTrue(response.getAlphabets().contains("A"));
        assertTrue(response.getAlphabets().contains("B"));
        assertTrue(response.getAlphabets().contains("C"));
        assertTrue(response.getAlphabets().contains("D"));
        assertTrue(response.getAlphabets().contains("O"));
        assertTrue(response.getAlphabets().contains("E"));
        
        // Check special characters
        assertTrue(response.getSpecialCharacters().isEmpty());
        
        // Check sum
        assertEquals("0", response.getSum());
        
        // Check concat string - should be "EoDdCbAa"
        assertEquals("EoDdCbAa", response.getConcatString());
    }

    @Test
    public void testOnlyNumbers() {
        requestDto.setData(Arrays.asList("1", "2", "3", "4", "5"));
        
        ResponseDto response = dataProcessingService.processData(requestDto);
        
        assertTrue(response.isSuccess());
        assertEquals(3, response.getOddNumbers().size());
        assertEquals(2, response.getEvenNumbers().size());
        assertTrue(response.getAlphabets().isEmpty());
        assertTrue(response.getSpecialCharacters().isEmpty());
        assertEquals("15", response.getSum());
    }

    @Test
    public void testOnlyAlphabets() {
        requestDto.setData(Arrays.asList("abc", "def"));
        
        ResponseDto response = dataProcessingService.processData(requestDto);
        
        assertTrue(response.isSuccess());
        assertTrue(response.getOddNumbers().isEmpty());
        assertTrue(response.getEvenNumbers().isEmpty());
        assertEquals(6, response.getAlphabets().size());
        assertTrue(response.getSpecialCharacters().isEmpty());
        assertEquals("0", response.getSum());
        assertNotNull(response.getConcatString());
    }

    @Test
    public void testEmptyArray() {
        requestDto.setData(Arrays.asList());
        
        ResponseDto response = dataProcessingService.processData(requestDto);
        
        assertTrue(response.isSuccess());
        assertTrue(response.getOddNumbers().isEmpty());
        assertTrue(response.getEvenNumbers().isEmpty());
        assertTrue(response.getAlphabets().isEmpty());
        assertTrue(response.getSpecialCharacters().isEmpty());
        assertEquals("0", response.getSum());
        assertEquals("", response.getConcatString());
    }

    @Test
    public void testMixedSpecialCharactersAndNumbers() {
        requestDto.setData(Arrays.asList("@", "#", "!"));
        
        ResponseDto response = dataProcessingService.processData(requestDto);
        
        assertTrue(response.isSuccess());
        assertTrue(response.getOddNumbers().isEmpty());
        assertTrue(response.getEvenNumbers().isEmpty());
        assertTrue(response.getAlphabets().isEmpty());
        assertEquals(3, response.getSpecialCharacters().size());
        assertEquals("0", response.getSum());
    }

    @Test
    public void testLargeNumbers() {
        requestDto.setData(Arrays.asList("1000", "999", "50"));
        
        ResponseDto response = dataProcessingService.processData(requestDto);
        
        assertTrue(response.isSuccess());
        assertEquals(1, response.getOddNumbers().size());
        assertEquals(2, response.getEvenNumbers().size());
        assertEquals("2049", response.getSum());
    }

    @Test
    public void testNegativeNumbers() {
        requestDto.setData(Arrays.asList("-5", "-4", "3"));
        
        ResponseDto response = dataProcessingService.processData(requestDto);
        
        assertTrue(response.isSuccess());
        // Negative odd number
        assertTrue(response.getOddNumbers().stream().anyMatch(n -> n.equals("-5")));
        // Negative even number
        assertTrue(response.getEvenNumbers().stream().anyMatch(n -> n.equals("-4")));
        assertEquals("-6", response.getSum());
    }

    @Test
    public void testZero() {
        requestDto.setData(Arrays.asList("0", "1", "2"));
        
        ResponseDto response = dataProcessingService.processData(requestDto);
        
        assertTrue(response.isSuccess());
        assertTrue(response.getEvenNumbers().contains("0"));
        assertEquals("3", response.getSum());
    }

    @Test
    public void testMixedCase() {
        requestDto.setData(Arrays.asList("aB", "Cd"));
        
        ResponseDto response = dataProcessingService.processData(requestDto);
        
        assertTrue(response.isSuccess());
        assertEquals(4, response.getAlphabets().size());
        // All should be uppercase
        for (String alphabet : response.getAlphabets()) {
            assertEquals(alphabet, alphabet.toUpperCase());
        }
    }
}
