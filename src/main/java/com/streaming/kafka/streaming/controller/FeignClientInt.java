package com.streaming.kafka.streaming.controller;

import com.streaming.kafka.streaming.CoinPriceDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@FeignClient(name = "coingecko-client", url = "https://api.coingecko.com")
public interface FeignClientInt {
    @GetMapping("/api/v3/simple/price")
    public Map<String , CoinPriceDto> getPrices (
            @RequestParam("ids") String ids ,
            @RequestParam("vs_currencies") String vs_currencies ,
            @RequestParam("CG-LJALCAa4YUSPehzngQPcjBmL") String key ) ;


}
