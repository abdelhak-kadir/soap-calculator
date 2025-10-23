package com.example.jaxws;

import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.jws.WebParam;

@WebService(name = "CalculatriceService", targetNamespace = "http://jaxws.example.com/")
public class CalculatriceService {

    @WebMethod(operationName = "add")
    public int add(
            @WebParam(name = "a") int a,
            @WebParam(name = "b") int b) {

        System.out.println(" ADDITION - Paramètres reçus: a=" + a + ", b=" + b);
        int result = a + b;
        System.out.println("Résultat: " + result);
        return result;
    }
}