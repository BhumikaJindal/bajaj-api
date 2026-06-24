package com.bajaj.oa.service;

import com.bajaj.oa.dto.BfhlRequest;
import com.bajaj.oa.dto.BfhlResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Override
    public BfhlResponse processData(BfhlRequest request) {
        BfhlResponse response = new BfhlResponse();
        
        // Fill in your specific details before deployment
        response.setIs_success(true);
        response.setUser_id("bhumika_jindal_09052005"); // Make sure to replace with your actual DOB
        response.setEmail("bhumika0315.be23@chitkara.edu.in");
        response.setRoll_number("2310990317");

        List<String> odd = new ArrayList<>();
        List<String> even = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> special = new ArrayList<>();
        long sum = 0;
        StringBuilder alphaConcat = new StringBuilder();

        if (request.getData() != null) {
            for (String item : request.getData()) {
                if (item.matches("^-?\\d+$")) {
                    long num = Long.parseLong(item);
                    sum += num;
                    if (num % 2 == 0) {
                        even.add(item);
                    } else {
                        odd.add(item);
                    }
                } else if (item.matches("^[a-zA-Z]+$")) {
                    alphabets.add(item.toUpperCase());
                    alphaConcat.append(item);
                } else {
                    special.add(item);
                }
            }
        }

        response.setEven_numbers(even);
        response.setOdd_numbers(odd);
        response.setAlphabets(alphabets);
        response.setSpecial_characters(special);
        response.setSum(String.valueOf(sum));

        // Logic for Alternating Caps on Reversed String
        String reversed = alphaConcat.reverse().toString();
        StringBuilder altCaps = new StringBuilder();
        for (int i = 0; i < reversed.length(); i++) {
            char c = reversed.charAt(i);
            if (i % 2 == 0) {
                altCaps.append(Character.toUpperCase(c));
            } else {
                altCaps.append(Character.toLowerCase(c));
            }
        }
        response.setConcat_string(altCaps.toString());

        return response;
    }
}
