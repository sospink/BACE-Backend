package com.example.backend.chain.startup;

import com.example.backend.chain.config.AutoRegisterItem;
import com.example.backend.chain.config.ContractProperties;
import com.example.backend.chain.service.RegistryContractService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.List;

@Slf4j
@Component
@Profile("dev")
public class ChainAutoRegisterRunner implements CommandLineRunner {

    private final ContractProperties contractProperties;
    private final RegistryContractService registryContractService;

    @Autowired
    public ChainAutoRegisterRunner(ContractProperties contractProperties,
                                   RegistryContractService registryContractService) {
        this.contractProperties = contractProperties;
        this.registryContractService = registryContractService;
    }

    @Override
    public void run(String... args) {
        if (!contractProperties.getAutoRegister().isEnabled()) {
            return;
        }
        List<AutoRegisterItem> items = contractProperties.getAutoRegister().getItems();
        if (items == null || items.isEmpty()) {
            return;
        }
        for (AutoRegisterItem item : items) {
            String bizKey = item.getBizKey();
            if (!StringUtils.hasText(bizKey) && StringUtils.hasText(item.getBizKeyText())) {
                bizKey = com.example.backend.chain.util.BizKeyUtil.keccak(item.getBizKeyText());
            }
            if (!StringUtils.hasText(bizKey) || !StringUtils.hasText(item.getContractAddress())) {
                log.warn("skip auto register: empty bizKey/contractAddress");
                continue;
            }
            try {
                Object mapping = registryContractService.get(bizKey);
                if (mapping instanceof List) {
                    List list = (List) mapping;
                    if (list.size() >= 2) {
                        String address = String.valueOf(list.get(0));
                        String active = String.valueOf(list.get(1));
                        if (item.getContractAddress().equalsIgnoreCase(address)
                                && String.valueOf(item.isActive()).equalsIgnoreCase(active)) {
                            log.info("auto register skip: bizKey already mapped {} -> {}", item.getBizKey(), address);
                            continue;
                        }
                    }
                }
            } catch (Exception ex) {
                log.warn("auto register get mapping failed, will try register. bizKey={}", bizKey);
            }
            Object result = registryContractService.register(bizKey, item.getContractAddress(), item.isActive());
            log.info("auto register done: bizKey={} addr={} result={}", bizKey, item.getContractAddress(), result);
        }
    }
}
