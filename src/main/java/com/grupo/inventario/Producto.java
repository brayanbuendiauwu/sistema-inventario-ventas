package com.grupo.inventario;
public class Producto {
 private final int id; private String nombre; private double precio; private int cantidad;
 public Producto(int id,String nombre,double precio,int cantidad){this.id=id;this.nombre=nombre;this.precio=precio;this.cantidad=cantidad;}
 public int getId(){return id;} public String getNombre(){return nombre;} public double getPrecio(){return precio;} public int getCantidad(){return cantidad;}
 public void actualizar(String n,double p,int c){nombre=n;precio=p;cantidad=c;}
 public boolean descontar(int u){if(u<=0||u>cantidad)return false;cantidad-=u;return true;}
 public String toString(){return "ID: "+id+" | "+nombre+" | Precio: $"+String.format("%.2f",precio)+" | Existencias: "+cantidad;}
}
