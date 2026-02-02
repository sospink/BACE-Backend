package com.example.backend.chain.controller;

import com.example.backend.chain.dto.EntryInvokeRequest;
import com.example.backend.chain.dto.EntryQueryRequest;
import com.example.backend.chain.service.EntryContractService;
import com.example.backend.common.model.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/chain")
@Validated
public class ChainGatewayController {

    private final EntryContractService entryContractService;

    @Autowired
    public ChainGatewayController(EntryContractService entryContractService) {
        this.entryContractService = entryContractService;
    }

    @PostMapping("/invoke")
    public Result<Object> invoke(@Valid @RequestBody EntryInvokeRequest request) {
        return Result.success(entryContractService.invoke(request));
    }

    @PostMapping("/query")
    public Result<Object> query(@Valid @RequestBody EntryQueryRequest request) {
        return Result.success(entryContractService.query(request));
    }
}
