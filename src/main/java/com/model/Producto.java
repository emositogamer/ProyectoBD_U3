/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.model;

public class Producto {
    private int idProducto;
    private String nombre;
    private String descripcion;
    private double precio;
    private int cantidad;
    
    // Constructores
    public Producto(int idProducto, String nombre, String descripcion, double precio, int cantidad){
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.cantidad = cantidad;
    }
    
    public Producto(){
        
    }
    
    // Atributos
    public void setIdProducto(int idProducto){
        this.idProducto = idProducto;
    }
    
    public int getIdProducto(){
        return idProducto;
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public void setDescripcion(String descripcion){
        this.descripcion = descripcion;
    }
    
    public String getDescripcion(){
        return descripcion;
    }
    
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public double getPrecio() {
        return precio;
    }
    
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getCantidad() {
        return cantidad;
    }
    
    // Metodos
    
    @Override
    public String toString() {
        return "Producto{idProducto=" + idProducto + ", nombre=" + nombre
                + ", descripcion=" + descripcion + ", precio=" + precio
                + ", cantidad=" + cantidad + "}";
    }
}
