package com.example.wallet_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WalletController {

    @GetMapping("/{userId}")
    public String getBalance(@PathVariable String userId) {
        // For now, just a dummy response to prove it works
        return "Wallet for " + userId + " has balance: ₹1000.00";
    }

}
