package com.example.userdetails.postgres.service;


import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ISBNService {

    public String getISBNDetails() {
        String url = "http://www.dneonline.com/calculator.asmx";
        String soapRequest = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:val=\"http://www.example.com/validate\">\n" +
                "   <soapenv:Header/>\n" +
                "   <soapenv:Body>\n" +
                "      <val:ValidateISBNRequest>\n" +
                "         <val:ISBN>9783161484100</val:ISBN>\n" +
                "      </val:ValidateISBNRequest>\n" +
                "   </soapenv:Body>\n" +
                "</soapenv:Envelope>";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_XML);
        headers.set("SOAPAction", "http://tempuri.org/Add");
        HttpEntity<String> request = new HttpEntity<>(soapRequest, headers);

        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);

        return response.getBody();
    }
}
