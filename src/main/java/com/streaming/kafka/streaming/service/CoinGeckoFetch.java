package com.streaming.kafka.streaming.service;

import com.streaming.kafka.streaming.CoinPriceDto;
import com.streaming.kafka.streaming.controller.FeignClientInt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Map;


@Service
public class CoinGeckoFetch {
    @Autowired
    FeignClientInt feignClientInt ;
    @Autowired
    KafkaProducerService kafkaProducerService;

    @Scheduled(fixedRate = 2000)
    public void printLiveData(){

        Map<String , CoinPriceDto> data = feignClientInt.getPrices("bitcoin,ethereum" , "usd,eur" , "coingeck_key_here") ;
        String message = "Bitcoin { use : " + data.get("bitcoin").getUsd() + " , eur :" + data.get("bitcoin").getEur() + " } AND " + " Ethereum { use : " + data.get("ethereum").getUsd() + " , eur :" + data.get("ethereum").getEur() + " }";
        System.out.println(message);
        kafkaProducerService.sendMessage(message);
    }

}
