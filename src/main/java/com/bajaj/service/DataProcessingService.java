package com.bajaj.service;

import com.bajaj.dto.RequestDto;
import com.bajaj.dto.ResponseDto;

public interface DataProcessingService {
    ResponseDto processData(RequestDto requestDto);
}
