package com.bajaj.oa.service;
import com.bajaj.oa.dto.BfhlRequest;
import com.bajaj.oa.dto.BfhlResponse;

public interface BfhlService {
    BfhlResponse processData(BfhlRequest request);
}
