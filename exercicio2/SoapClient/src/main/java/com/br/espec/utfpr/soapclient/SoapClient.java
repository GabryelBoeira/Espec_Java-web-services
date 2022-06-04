/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.br.espec.utfpr.soapclient;

import com.br.espec.utfpr.soapclient.service.SoapWebService;

/**
 *
 * @author gabryelboeira
 */
public class SoapClient {

    public static void main(String[] args) {
        System.out.println("####   Inicio #########");
        
        String soapEndpointUrl = "http://localhost:8080/SoapServer/SoapServer?wsdl";
        String soapAction = "http://localhost:8080/SoapServer/SoapServer";
        
        SoapWebService sc = new SoapWebService();
        sc.callSoapWebService(soapEndpointUrl, soapAction);

        System.out.println("Fim!");    }
}
