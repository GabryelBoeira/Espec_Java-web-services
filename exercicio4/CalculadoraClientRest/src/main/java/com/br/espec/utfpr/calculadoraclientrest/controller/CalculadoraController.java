package com.br.espec.utfpr.calculadoraclientrest.controller;

import com.br.espec.utfpr.calculadoraclientrest.service.SomarNumerosService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

/**
 *
 * @author 
 */
@Path("processar")
public class CalculadoraController {
    
    @GET
    @Path("/enviarParaSomar/{numA}/{numB}")
    public String enviarParaSomar(@PathParam("numA") int numA, @PathParam("numB") int numB){
        return new SomarNumerosService().SomarDoisNumeros(numA, numB);    
    }
}
