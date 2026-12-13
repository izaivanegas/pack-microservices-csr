package com.minutes.microservices.currency_conversion_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
//import org.springframework.web.client.RestTemplate;
import java.math.BigDecimal;
//import java.util.HashMap;

@RestController
public class CurrencyConversionController {

    @Autowired
    private Environment environment;


    @Autowired
    CurrencyConversionProxy proxy;

    @GetMapping("/currency-conversion/from/{from}/to/{to}/quantity/{quantity}")
    public CurrencyConversion calculateCurrencyConverison(@PathVariable("from") String from, @PathVariable("to") String to, @PathVariable("quantity")BigDecimal quantity){

       RestClient restClient = RestClient.create();

        ResponseEntity<CurrencyConversion> responseEntity = restClient.get()
                .uri("http://localhost:8000/currency-exchange/from/{from}/to/{to}",from,to)
                .retrieve()
                .toEntity(CurrencyConversion.class);

        /*
        HashMap<String,String> uriVariables= new HashMap<>();
        uriVariables.put("from",from);
        uriVariables.put("to", to);
        ResponseEntity<CurrencyConversion> forEntity =
        new RestTemplate().getForEntity
                ("http://localhost:8000/currency-exchange/from/{from}}/to/{to}}"
                        , CurrencyConversion.class, uriVariables);*/
                        

        CurrencyConversion currencyConversion = responseEntity.getBody();

        System.out.println("Mi informacion :  " + currencyConversion.getConversionMultiple());

        if(currencyConversion == null){
            throw new RuntimeException("La respuesta no fue la esperada");
        }
        return new CurrencyConversion(currencyConversion.getId(), from, to,
                currencyConversion.getConversionMultiple(), quantity, 
                
                currencyConversion.getConversionMultiple().multiply(quantity)
                ,
                currencyConversion.getEnviroment());
    }


    @GetMapping("/currency-conversion-feign/from/{from}/to/{to}/quantity/{quantity}")
    public CurrencyConversion calculateCurrencyConverisonFeigns(@PathVariable("from") String from, @PathVariable("to") String to, @PathVariable("quantity")BigDecimal quantity){

        CurrencyConversion currencyConversion = proxy.retriveExchangeValue(from,to);

        return new CurrencyConversion(currencyConversion.getId(), from, to,
                currencyConversion.getConversionMultiple(), quantity,

                currencyConversion.getConversionMultiple().multiply(quantity)
                ,
                currencyConversion.getEnviroment());
    }


}
