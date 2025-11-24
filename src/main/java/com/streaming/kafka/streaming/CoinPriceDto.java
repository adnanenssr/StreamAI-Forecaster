package com.streaming.kafka.streaming;

public class CoinPriceDto {
    long usd ;
    long eur ;

    public long getEur() {
        return eur;
    }

    public void setEur(long eur) {
        this.eur = eur;
    }

    public long getUsd() {
        return usd;
    }

    public void setUsd(long usd) {
        this.usd = usd;
    }
}


