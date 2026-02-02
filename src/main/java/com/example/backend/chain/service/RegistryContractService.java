package com.example.backend.chain.service;

import com.example.backend.chain.config.ContractProperties;
import com.example.backend.chain.config.WebaseFrontProperties;
import com.example.backend.chain.dto.WebaseEncodeFunctionRequest;
import com.example.backend.chain.dto.WebaseQueryRequest;
import com.example.backend.chain.dto.WebaseTransHandleRequest;
import com.example.backend.chain.dto.WebaseTransHandleWithSignRequest;
import com.example.backend.chain.util.BizKeyUtil;
import com.example.backend.common.exception.BizException;
import com.example.backend.common.model.ErrorCode;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.util.StreamUtils;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

@Service
public class RegistryContractService {

    private final WebaseFrontClient webaseFrontClient;
    private final WebaseFrontProperties webaseProps;
    private final ContractProperties contractProps;
    private final ResourceLoader resourceLoader;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Autowired
    public RegistryContractService(WebaseFrontClient webaseFrontClient,
                                   WebaseFrontProperties webaseProps,
                                   ContractProperties contractProps,
                                   ResourceLoader resourceLoader) {
        this.webaseFrontClient = webaseFrontClient;
        this.webaseProps = webaseProps;
        this.contractProps = contractProps;
        this.resourceLoader = resourceLoader;
    }

    public Object register(String bizKey, String contractAddr, boolean active) {
        String registryAddr = contractProps.getRegistry().getAddress();
        if (!StringUtils.hasText(registryAddr)) {
            throw new BizException(ErrorCode.PARAM_ERROR, "registry address 不能为空");
        }
        if (!StringUtils.hasText(bizKey) || !StringUtils.hasText(contractAddr)) {
            throw new BizException(ErrorCode.PARAM_ERROR, "bizKey/contractAddr 不能为空");
        }
        List<Object> abi = loadAbiList(contractProps.getRegistry().getAbiFile());

        if (StringUtils.hasText(webaseProps.getSignUserId())) {
            WebaseTransHandleWithSignRequest req = new WebaseTransHandleWithSignRequest();
            fillCommon(req, registryAddr, abi, "register", Arrays.asList(bizKey, contractAddr, active));
            req.setSignUserId(webaseProps.getSignUserId());
            return webaseFrontClient.handleWithSign(req);
        }

        WebaseTransHandleRequest req = new WebaseTransHandleRequest();
        fillCommon(req, registryAddr, abi, "register", Arrays.asList(bizKey, contractAddr, active));
        req.setUser(webaseProps.getUser());
        if (!StringUtils.hasText(req.getUser())) {
            throw new BizException(ErrorCode.PARAM_ERROR, "user 不能为空");
        }
        return webaseFrontClient.handle(req);
    }

    public Object get(String bizKey) {
        String registryAddr = contractProps.getRegistry().getAddress();
        if (!StringUtils.hasText(registryAddr)) {
            throw new BizException(ErrorCode.PARAM_ERROR, "registry address 不能为空");
        }
        List<Object> abi = loadAbiList(contractProps.getRegistry().getAbiFile());

        WebaseEncodeFunctionRequest encodeReq = new WebaseEncodeFunctionRequest();
        encodeReq.setContractAbi(abi);
        encodeReq.setFuncName("get");
        encodeReq.setFuncParam(Arrays.asList(bizKey));
        String encodeStr = webaseFrontClient.encodeFunction(encodeReq);

        WebaseQueryRequest queryRequest = new WebaseQueryRequest();
        queryRequest.setEncodeStr(encodeStr);
        queryRequest.setGroupId(webaseProps.getGroupId());
        queryRequest.setContractAbi(readAbiRaw(contractProps.getRegistry().getAbiFile()));
        queryRequest.setFuncName("get");
        queryRequest.setUserAddress(webaseProps.getUser());
        queryRequest.setContractAddress(registryAddr);
        return webaseFrontClient.query(queryRequest);
    }

    public Object registerByText(String bizKeyText, String contractAddr, boolean active) {
        if (!StringUtils.hasText(bizKeyText)) {
            throw new BizException(ErrorCode.PARAM_ERROR, "bizKeyText 不能为空");
        }
        String bizKey = BizKeyUtil.keccak(bizKeyText);
        return register(bizKey, contractAddr, active);
    }

    public Object getByText(String bizKeyText) {
        if (!StringUtils.hasText(bizKeyText)) {
            throw new BizException(ErrorCode.PARAM_ERROR, "bizKeyText 不能为空");
        }
        String bizKey = BizKeyUtil.keccak(bizKeyText);
        return get(bizKey);
    }

    private void fillCommon(Object req, String contractAddress, List<Object> abi, String funcName, List<Object> params) {
        if (req instanceof WebaseTransHandleRequest) {
            WebaseTransHandleRequest r = (WebaseTransHandleRequest) req;
            r.setGroupId(webaseProps.getGroupId());
            r.setContractAbi(abi);
            r.setFuncName(funcName);
            r.setFuncParam(params);
            r.setUseCns(false);
            r.setContractAddress(contractAddress);
        } else if (req instanceof WebaseTransHandleWithSignRequest) {
            WebaseTransHandleWithSignRequest r = (WebaseTransHandleWithSignRequest) req;
            r.setGroupId(webaseProps.getGroupId());
            r.setContractAbi(abi);
            r.setFuncName(funcName);
            r.setFuncParam(params);
            r.setUseCns(false);
            r.setContractAddress(contractAddress);
        }
    }

    private List<Object> loadAbiList(String abiFile) {
        try {
            String json = readAbiRaw(abiFile);
            return objectMapper.readValue(json, new TypeReference<List<Object>>() {});
        } catch (Exception ex) {
            throw new BizException(ErrorCode.SYSTEM_ERROR, "读取 Registry ABI 失败");
        }
    }

    private String readAbiRaw(String abiFile) {
        try {
            Resource resource = resourceLoader.getResource(abiFile);
            byte[] bytes;
            try (java.io.InputStream inputStream = resource.getInputStream()) {
                bytes = StreamUtils.copyToByteArray(inputStream);
            }
            return new String(bytes, StandardCharsets.UTF_8);
        } catch (Exception ex) {
            throw new BizException(ErrorCode.SYSTEM_ERROR, "读取 Registry ABI 文件失败");
        }
    }
}
