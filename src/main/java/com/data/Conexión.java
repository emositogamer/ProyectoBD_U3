/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Conexión {
    
    private static final String URL ="jdbc:mysql://127.0.0.1:3306/appempresa";
    private static final String USER = "root";
    private static final String PASSWORD = "root";
    Connection conn = null;
    
    public Connection conectar(){
        
        try{
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión establecida");
            // nombre ex es una Exception
        } catch(Exception ex){
            System.out.println("Exception:"+ex.toString());
            
        }
        
        return conn;
    }
    
    public void cerrarConexion(){
        
    try{
        if(conn != null){
            conn.close();
            System.out.println("Conexión cerrada");
            }
        }catch(SQLException e){
        System.out.println("Excepción: " + e.getMessage()); 
            }
    }//fin del metodo
}
