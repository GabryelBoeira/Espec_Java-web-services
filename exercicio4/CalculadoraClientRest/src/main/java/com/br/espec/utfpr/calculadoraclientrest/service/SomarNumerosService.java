/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.br.espec.utfpr.calculadoraclientrest.service;

import jakarta.ws.rs.ClientErrorException;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

/**
 *
 * @author gabryelboeira
 * @since 14 de jun. de 2022
 */
public class SomarNumerosService {

    private final WebTarget webTarget;
    private final Client calcSomar;
    private static final String SOMAR_URI = "http://localhost:8080/SomarNumerosRestService/calcServer/";

    public SomarNumerosService() {
        //Abrir Conexao no construtor
        calcSomar = jakarta.ws.rs.client.ClientBuilder.newClient();
        webTarget = calcSomar.target(SOMAR_URI).path("somar");
    }

    public Response testarConexao() throws ClientErrorException {
        Response resource = webTarget.request().get();
        return resource;
    }

    //    @Path("/doisNumeros/{numA}/{numB}")
    public String SomarDoisNumeros(final int numA, final int numB) throws ClientErrorException {

        String retorno = webTarget.path("doisNumeros")
                .path("/" + numA)
                .path("/" + numB)
                .request(MediaType.TEXT_PLAIN).get(String.class);

        this.fecharConexao();

        return retorno;
    }

    public void fecharConexao() {
        calcSomar.close();
    }

}
