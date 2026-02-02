package com.example.backend.chain.dto;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class WebaseEncodeFunctionRequest {
    private List<Object> contractAbi = new ArrayList<Object>();
    private String funcName;
    private List<Object> funcParam = new ArrayList<Object>();
}
