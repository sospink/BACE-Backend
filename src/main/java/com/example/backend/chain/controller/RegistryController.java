package com.example.backend.chain.controller;

import com.example.backend.chain.dto.RegistryRegisterRequest;
import com.example.backend.chain.service.RegistryContractService;
import com.example.backend.common.model.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/chain/registry")
@Validated
public class RegistryController {

    private final RegistryContractService registryContractService;

    @Autowired
    public RegistryController(RegistryContractService registryContractService) {
        this.registryContractService = registryContractService;
    }

    @PostMapping("/register")
    public Result<Object> register(@Valid @RequestBody RegistryRegisterRequest request) {
        if (request.getBizKey() != null && request.getBizKey().trim().length() > 0) {
            return Result.success(registryContractService.register(
                    request.getBizKey(),
                    request.getContractAddress(),
                    request.isActive()
            ));
        }
        return Result.success(registryContractService.registerByText(
                request.getBizKeyText(),
                request.getContractAddress(),
                request.isActive()
        ));
    }

    @PostMapping("/get")
    public Result<Object> get(@Valid @RequestBody RegistryRegisterRequest request) {
        if (request.getBizKey() != null && request.getBizKey().trim().length() > 0) {
            return Result.success(registryContractService.get(request.getBizKey()));
        }
        return Result.success(registryContractService.getByText(request.getBizKeyText()));
    }
}
