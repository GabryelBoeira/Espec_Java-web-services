package com.br.espec.utfpr.somarnumerosrestservice.controller;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

/**
 *
 * @author 
 */
@Path("somar")
public class CalculadoraController {
    
    @GET
    @Path("/doisNumeros/{numA}/{numB}")
    @Produces(MediaType.TEXT_PLAIN)
    public String somarDoisNumeros(@PathParam("numA") int numA, @PathParam("numB") int numB) {
        try {            
            int result = numA + numB;
            
            return "Resultado da soma e: " + result;                
        } catch (Exception e) {            
            return "Nao foi possivel calcular valores informados invalidos ";
        }       
    }
}
