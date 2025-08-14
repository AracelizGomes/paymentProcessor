package com.paymentprocessor.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.paymentprocessor.model.Wallet;
import com.paymentprocessor.service.WalletService;

@RestController
@RequestMapping("/wallets")
public class WalletController {
    @Autowired
    WalletService walletService;

    @PostMapping
    public void addWallet(@RequestBody Wallet wallet) {
        walletService.addWallet(UUID.randomUUID().toString(), wallet);
    }
    
    
}
