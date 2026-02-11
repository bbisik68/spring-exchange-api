package com.bayramisik.api.Controllers;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/")
public class ApiController {

    @Value("${ExchangeRate_API}")
    private String apiKey;

    private String apiUrl;
    @PostConstruct
    void init(){
        apiUrl = "https://v6.exchangerate-api.com/v6/" + apiKey + "/latest/";
    }


    private final RestClient restClient = RestClient.create();

    @GetMapping("api")
    public Double convert(
            @RequestParam String from,
            @RequestParam String to){

        ExchangeResponse response = restClient.get()
                .uri("https://v6.exchangerate-api.com/v6/{key}/latest/{base}",
                        apiKey, from.toUpperCase())
                .retrieve()
                .body(ExchangeResponse.class);

        return response.conversion_rates().get(to.toUpperCase());
    }

}
