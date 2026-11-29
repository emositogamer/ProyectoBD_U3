/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.data;

import com.model.Producto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO{
    Conexión miConexion = new Conexión();

    public List<Producto> consulta(){
        List<Producto> lista = new ArrayList<>();
        String sql = "select * from productos";

        try{
            Connection con = miConexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                Producto p = new Producto();
                p.setIdProducto(rs.getInt("idProducto"));
                p.setNombre(rs.getString("nombre"));
                p.setDescripcion(rs.getString("descripcion"));
                p.setPrecio(rs.getDouble("precio"));
                p.setCantidad(rs.getInt("cantidad"));
                lista.add(p);
            }
        }catch(SQLException ex){
            System.out.println("Exception: " + ex.toString());
        }
        return lista;
    }

    public void guardar(Producto p){
        String sql = "insert into productos(nombre, descripcion, precio, cantidad) values(?,?,?,?)";

        try{
            Connection con = miConexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.setDouble(3, p.getPrecio());
            ps.setInt(4, p.getCantidad());
            ps.executeUpdate();
        }catch(SQLException ex){
            System.out.println("Exception: " + ex.toString());
        }
    }

    public void eliminar(int id){
        String sql = "delete from productos where idProducto = ?";

        try{
            Connection con = miConexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        }catch(SQLException ex){
            System.out.println("Exception: " + ex.toString());
        }
    }

    public void actualizar(Producto p){
        String sql = "update productos set nombre = ?, descripcion = ?, precio = ?, cantidad = ? where idProducto = ?";

        try{
            Connection con = miConexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.setDouble(3, p.getPrecio());
            ps.setInt(4, p.getCantidad());
            ps.setInt(5, p.getIdProducto());
            ps.executeUpdate();
        }catch(SQLException ex){
            System.out.println("Exception: " + ex.toString());
        }
    }
}
