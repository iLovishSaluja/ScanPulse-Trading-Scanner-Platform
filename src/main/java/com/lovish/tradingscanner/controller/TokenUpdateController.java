package com.lovish.tradingscanner.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lovish.tradingscanner.service.StockTokenUpdater;

@RestController
@RequestMapping("/admin/token")
public class TokenUpdateController {


private final StockTokenUpdater updater;


public TokenUpdateController(StockTokenUpdater updater){
    this.updater = updater;
}


@GetMapping("/update")
public String update(){

    updater.updateTokens();

    return "Token update completed";

}

}
