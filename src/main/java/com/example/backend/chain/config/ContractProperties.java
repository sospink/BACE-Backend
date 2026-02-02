package com.example.backend.chain.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.ArrayList;
import java.util.List;

@Data
@ConfigurationProperties(prefix = "app.contract")
public class ContractProperties {

    private Registry registry = new Registry();
    private AutoRegister autoRegister = new AutoRegister();

    @Data
    public static class Registry {
        private String address;
        private String abiFile = "classpath:contract/Registry.abi";
    }

    @Data
    public static class AutoRegister {
        private boolean enabled = false;
        private List<AutoRegisterItem> items = new ArrayList<AutoRegisterItem>();
    }
}
