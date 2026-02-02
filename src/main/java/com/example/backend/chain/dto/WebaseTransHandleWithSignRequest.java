package com.example.backend.chain.dto;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class WebaseTransHandleWithSignRequest {
    private int groupId = 1;
    private String signUserId;
    private String contractName;
    private String version;
    private String contractAddress;
    private String contractPath;
    private String funcName;
    private List<Object> contractAbi = new ArrayList<Object>();
    private List<Object> funcParam = new ArrayList<Object>();
    private boolean useCns = false;
    private String cnsName;
}
