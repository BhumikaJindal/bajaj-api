package com.bajaj.oa.controller;

import com.bajaj.oa.dto.BfhlRequest;
import com.bajaj.oa.dto.BfhlResponse;
import com.bajaj.oa.service.BfhlService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bfhl")
@CrossOrigin(origins = "*") // Good practice if they test via a frontend script
public class BfhlController {

    private final BfhlService bfhlService;

    public BfhlController(BfhlService bfhlService) {
        this.bfhlService = bfhlService;
    }

    @PostMapping
    public ResponseEntity<BfhlResponse> processArray(@RequestBody BfhlRequest request) {
        try {
            if (request == null || request.getData() == null) {
                throw new IllegalArgumentException("Invalid input data");
            }
            BfhlResponse response = bfhlService.processData(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            BfhlResponse errorResponse = new BfhlResponse();
            errorResponse.setIs_success(false);
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
}
