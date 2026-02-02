package com.example.backend.chain.util;

import org.web3j.crypto.Hash;
import org.web3j.utils.Numeric;

import java.nio.charset.StandardCharsets;

public final class BizKeyUtil {
    private BizKeyUtil() {
    }

    public static String keccak(String text) {
        byte[] hash = Hash.sha3(text.getBytes(StandardCharsets.UTF_8));
        return Numeric.toHexString(hash);
    }
}
