package com.paymentprocessor.service;

import java.util.concurrent.ConcurrentHashMap;

import com.paymentprocessor.model.Wallet;

public class WalletService {

    private final ConcurrentHashMap<String, Wallet> walletMap = new ConcurrentHashMap<>();

    public void addWallet(String longId, Wallet wallet) {
        walletMap.put(longId, wallet);
    }
    
}
