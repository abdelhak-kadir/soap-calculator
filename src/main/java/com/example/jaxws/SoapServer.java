package com.example.jaxws;

import javax.xml.ws.Endpoint;

public class SoapServer {
    public static void main(String[] args) {
        String url = "http://localhost:8081/calculatrice";
        Endpoint.publish(url, new CalculatriceService());
        System.out.println("✅ Service SOAP démarré sur : " + url);
        System.out.println("📄 WSDL disponible à : " + url + "?wsdl");
    }
}