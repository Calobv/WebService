/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mipaquete;

import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.jws.WebParam;

/**
 *
 * @author hmclh
 */
@WebService(serviceName = "server")
public class server {

    /**
     * This is a sample web service operation
     */
    @WebMethod(operationName = "hello")
    public String hello(@WebParam(name = "name") String txt) {
        return "Hello " + txt + " !";
    }
    
    @WebMethod(operationName = "goodbye")
    public String bye(@WebParam(name = "name") String txt) {
        return "Good bye " + txt + " !";
    }

    // status para notas
    // josue -> alumno aprobado
    // max -> alumno reprobado
    // * -> alumno desconocido
    @WebMethod(operationName = "getStatus")
    public String validacionAlumno(@WebParam(name = "name") String txt) {
        if (txt.equals("josue")) {
            return "alumno aprobado";
        } else if (txt.equals("max")) {
             return "alumno reprobado";
        } else {
            return "alumno desconocido";
        }
    }
    
    // retornar el saldo segun numero de tel
    // 33445566 -> 1000
    // * -> 0
    
    @WebMethod(operationName = "getSaldo")
    public int saldo(@WebParam(name = "celular") String celular) {
        if (celular.equals("33445566")) {
            return 1000;
        } else {
            return 0;
        }
    }
   

}
