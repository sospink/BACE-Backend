package com.example.backend.chain.service;

import com.example.backend.chain.config.WebaseFrontProperties;
import com.example.backend.chain.dto.EntryInvokeRequest;
import com.example.backend.chain.dto.EntryQueryRequest;
import com.example.backend.chain.dto.WebaseEncodeFunctionRequest;
import com.example.backend.chain.dto.WebaseQueryRequest;
import com.example.backend.chain.dto.WebaseTransHandleRequest;
import com.example.backend.chain.dto.WebaseTransHandleWithSignRequest;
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
public class EntryContractService {

    private final WebaseFrontClient webaseFrontClient;
    private final WebaseFrontProperties properties;
    private final ResourceLoader resourceLoader;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Autowired
    public EntryContractService(WebaseFrontClient webaseFrontClient,
                                WebaseFrontProperties properties,
                                ResourceLoader resourceLoader) {
        this.webaseFrontClient = webaseFrontClient;
        this.properties = properties;
        this.resourceLoader = resourceLoader;
    }

    public Object invoke(EntryInvokeRequest request) {
        List<Object> abi = loadAbiList();
        List<Object> funcParam = Arrays.asList(request.getBizKey(), request.getMethod(), request.getDataHex());

        if (request.isUseSign()) {
            WebaseTransHandleWithSignRequest req = new WebaseTransHandleWithSignRequest();
            fillCommon(req, abi, funcParam, "invoke");
            req.setSignUserId(properties.getSignUserId());
            if (!StringUtils.hasText(req.getSignUserId())) {
                throw new BizException(ErrorCode.PARAM_ERROR, "signUserId 不能为空");
            }
            return webaseFrontClient.handleWithSign(req);
        }

        WebaseTransHandleRequest req = new WebaseTransHandleRequest();
        fillCommon(req, abi, funcParam, "invoke");
        req.setUser(properties.getUser());
        if (!StringUtils.hasText(req.getUser())) {
            throw new BizException(ErrorCode.PARAM_ERROR, "user 不能为空");
        }
        return webaseFrontClient.handle(req);
    }

    public Object query(EntryQueryRequest request) {
        List<Object> abi = loadAbiList();
        WebaseEncodeFunctionRequest encodeReq = new WebaseEncodeFunctionRequest();
        encodeReq.setContractAbi(abi);
        encodeReq.setFuncName("query");
        encodeReq.setFuncParam(Arrays.asList(request.getBizKey(), request.getMethod(), request.getDataHex()));
        String encodeStr = webaseFrontClient.encodeFunction(encodeReq);

        WebaseQueryRequest queryRequest = new WebaseQueryRequest();
        queryRequest.setEncodeStr(encodeStr);
        queryRequest.setGroupId(properties.getGroupId());
        queryRequest.setContractAbi(readAbiRaw());
        queryRequest.setFuncName("query");
        queryRequest.setUserAddress(properties.getUser());
        queryRequest.setContractAddress(properties.getContractAddress());
        return webaseFrontClient.query(queryRequest);
    }

    private void fillCommon(Object req, List<Object> abi, List<Object> funcParam, String funcName) {
        if (req instanceof WebaseTransHandleRequest) {
            WebaseTransHandleRequest r = (WebaseTransHandleRequest) req;
            r.setGroupId(properties.getGroupId());
            r.setContractAbi(abi);
            r.setFuncName(funcName);
            r.setFuncParam(funcParam);
            r.setUseCns(properties.isUseCns());
            r.setCnsName(properties.getCnsName());
            r.setVersion(properties.getVersion());
            r.setContractAddress(properties.getContractAddress());
        } else if (req instanceof WebaseTransHandleWithSignRequest) {
            WebaseTransHandleWithSignRequest r = (WebaseTransHandleWithSignRequest) req;
            r.setGroupId(properties.getGroupId());
            r.setContractAbi(abi);
            r.setFuncName(funcName);
            r.setFuncParam(funcParam);
            r.setUseCns(properties.isUseCns());
            r.setCnsName(properties.getCnsName());
            r.setVersion(properties.getVersion());
            r.setContractAddress(properties.getContractAddress());
        }
    }

    private List<Object> loadAbiList() {
        try {
            String json = readAbiRaw();
            return objectMapper.readValue(json, new TypeReference<List<Object>>() {});
        } catch (Exception ex) {
            throw new BizException(ErrorCode.SYSTEM_ERROR, "读取 Entry ABI 失败");
        }
    }

    private String readAbiRaw() {
        try {
            Resource resource = resourceLoader.getResource(properties.getEntryAbiFile());
            byte[] bytes;
            try (java.io.InputStream inputStream = resource.getInputStream()) {
                bytes = StreamUtils.copyToByteArray(inputStream);
            }
            return new String(bytes, StandardCharsets.UTF_8);
        } catch (Exception ex) {
            throw new BizException(ErrorCode.SYSTEM_ERROR, "读取 Entry ABI 文件失败");
        }
    }
}
