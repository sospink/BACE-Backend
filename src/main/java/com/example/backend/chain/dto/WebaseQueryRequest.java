package com.example.backend.chain.dto;

import lombok.Data;

@Data
public class WebaseQueryRequest {
    private String encodeStr;
    private String contractAddress;
    private String funcName;
    private String contractAbi;
    private String userAddress;
    private int groupId = 1;
}
