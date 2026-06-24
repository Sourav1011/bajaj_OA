package com.bajaj.service;

import com.bajaj.dto.RequestDto;
import com.bajaj.dto.ResponseDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class DataProcessingServiceImpl implements DataProcessingService {

    private static final String USER_ID = "john_doe_17091999";
    private static final String EMAIL = "john@xyz.com";
    private static final String ROLL_NUMBER = "ABCD123";

    @Override
    public ResponseDto processData(RequestDto requestDto) {
        try {
            log.info("Processing data: {}", requestDto.getData());

            List<String> oddNumbers = new ArrayList<>();
            List<String> evenNumbers = new ArrayList<>();
            List<String> alphabets = new ArrayList<>();
            List<String> specialCharacters = new ArrayList<>();
            long sum = 0;
            StringBuilder allAlphabets = new StringBuilder();

            // Process each item in the data array
            for (String item : requestDto.getData()) {
                if (item == null || item.isEmpty()) {
                    continue;
                }

                // Try to parse as a number
                if (isNumber(item)) {
                    try {
                        long number = Long.parseLong(item);
                        sum += number;

                        if (number % 2 == 0) {
                            evenNumbers.add(item);
                        } else {
                            oddNumbers.add(item);
                        }
                    } catch (NumberFormatException e) {
                        handleNonNumeric(item, alphabets, specialCharacters, allAlphabets);
                    }
                } else {
                    // Handle as string (could contain alphabets or special characters)
                    handleNonNumeric(item, alphabets, specialCharacters, allAlphabets);
                }
            }

            // Generate the concatenation string with alternating caps
            String concatString = generateConcatString(allAlphabets.toString());

            log.info("Processing complete. Even: {}, Odd: {}, Sum: {}", evenNumbers, oddNumbers, sum);

            return ResponseDto.builder()
                    .isSuccess(true)
                    .userId(USER_ID)
                    .email(EMAIL)
                    .rollNumber(ROLL_NUMBER)
                    .oddNumbers(oddNumbers)
                    .evenNumbers(evenNumbers)
                    .alphabets(alphabets)
                    .specialCharacters(specialCharacters)
                    .sum(String.valueOf(sum))
                    .concatString(concatString)
                    .build();

        } catch (Exception e) {
            log.error("Error processing data", e);
            return ResponseDto.builder()
                    .isSuccess(false)
                    .userId(USER_ID)
                    .email(EMAIL)
                    .rollNumber(ROLL_NUMBER)
                    .oddNumbers(new ArrayList<>())
                    .evenNumbers(new ArrayList<>())
                    .alphabets(new ArrayList<>())
                    .specialCharacters(new ArrayList<>())
                    .sum("0")
                    .concatString("")
                    .build();
        }
    }

    private void handleNonNumeric(String item, List<String> alphabets, List<String> specialCharacters, StringBuilder allAlphabets) {
        for (char c : item.toCharArray()) {
            if (Character.isAlphabetic(c)) {
                alphabets.add(String.valueOf(Character.toUpperCase(c)));
                allAlphabets.append(Character.toUpperCase(c));
            } else if (!Character.isDigit(c) && !Character.isWhitespace(c)) {
                specialCharacters.add(String.valueOf(c));
            }
        }
    }

    private boolean isNumber(String str) {
        try {
            Long.parseLong(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private String generateConcatString(String alphabets) {
        if (alphabets == null || alphabets.isEmpty()) {
            return "";
        }

        // Reverse the string
        String reversed = new StringBuilder(alphabets).reverse().toString();

        // Apply alternating caps: first char uppercase, second lowercase, etc.
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < reversed.length(); i++) {
            char c = reversed.charAt(i);
            if (i % 2 == 0) {
                result.append(Character.toUpperCase(c));
            } else {
                result.append(Character.toLowerCase(c));
            }
        }

        return result.toString();
    }
}
