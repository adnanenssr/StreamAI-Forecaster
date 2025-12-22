package com.streaming.kafka.streaming;

import com.streaming.kafka.streaming.controller.FeignClientInt;
import com.streaming.kafka.streaming.service.CoinGeckoFetch;
import com.streaming.kafka.streaming.service.KafkaProducerService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CoinGeckoFetchTest {
    @Mock
    private FeignClientInt feignClientInt;

    @Mock
    private KafkaProducerService kafkaProducerService;

    @InjectMocks
    private CoinGeckoFetch coinGeckoFetch;

    @Test
    void testPrintLiveData_Success() {
        // Arrange
        CoinPriceDto btc = new CoinPriceDto();
        btc.setUsd(50000);
        btc.setEur(45000);

        CoinPriceDto eth = new CoinPriceDto();
        eth.setUsd(3000);
        eth.setEur(2700);

        Map<String, CoinPriceDto> mockData = Map.of("bitcoin", btc, "ethereum", eth);

        when(feignClientInt.getPrices(anyString(), anyString(), anyString())).thenReturn(mockData);

        // Act
        coinGeckoFetch.printLiveData();

        // Assert
        verify(kafkaProducerService, times(1)).sendMessage(contains("Bitcoin"));
        verify(kafkaProducerService, times(1)).sendMessage(contains("Ethereum"));
    }
}
