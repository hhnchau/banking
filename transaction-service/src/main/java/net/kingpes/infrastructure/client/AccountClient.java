package net.kingpes.infrastructure.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;

@Component
public class AccountClient {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String accountServiceUrl = "http://localhost:8081/accounts";

    public  void debit(Long id, BigDecimal amount){
        restTemplate.postForObject(accountServiceUrl + "/" + id + "/debit/?amount=" + amount, null, Void.class);
    }

    public void credit(Long id, BigDecimal amount){
        restTemplate.postForObject(accountServiceUrl + "/" + id + "/credit?amount=" + amount, null, Void.class);
    }

}
