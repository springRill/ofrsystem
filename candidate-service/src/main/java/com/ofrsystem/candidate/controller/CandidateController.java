package com.ofrsystem.candidate.controller;

import com.ofrsystem.candidate.dto.CandidateRequest;
import com.ofrsystem.candidate.dto.CandidateResponse;
import com.ofrsystem.candidate.service.CandidateService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@Slf4j
@RestController
@RequestMapping("api/v1/candidate")
public class CandidateController {

    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @PostMapping("/process")
    public ResponseEntity<CandidateResponse> processCandidate(@Valid @RequestBody CandidateRequest candidateRequest) {
        log.info("receive candidateRequest: {}", candidateRequest);
        CandidateResponse candidateResponse = candidateService.processCandidate(candidateRequest);
        ResponseEntity<CandidateResponse> responseEntity = ResponseEntity
                .status(Objects.isNull(candidateRequest.id()) ? HttpStatus.CREATED : HttpStatus.OK)
                .body(candidateResponse);
        return responseEntity;
    }

    @ExceptionHandler({MethodArgumentNotValidException.class, HttpMessageNotReadableException.class})
    public ResponseEntity<String> validationExceptionHandler(Exception e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("validation exception: " + e);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> allExceptionHandler(Exception e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("unknown exception: " + e);
    }

}
