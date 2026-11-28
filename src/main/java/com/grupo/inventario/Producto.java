package com.grupo.inventario;

public class Producto {
 private final int id;
 private String nombre;
 private double precio;
 private int cantidad;

 public Producto(int id, String nombre, double precio, int cantidad) {
  if (nombre == null || nombre.trim().isEmpty()) {
   throw new IllegalArgumentException("El nombre no puede estar vacío.");
  }
  if (precio <= 0 || cantidad < 0) {
   throw new IllegalArgumentException("Precio o cantidad inválidos.");
  }

  this.id = id;
  this.nombre = nombre.trim();
  this.precio = precio;
  this.cantidad = cantidad;
 }

 public int getId() {
  return id;
 }

 public String getNombre() {
  return nombre;
 }

 public double getPrecio() {
  return precio;
 }

 public int getCantidad() {
  return cantidad;
 }

 public void actualizar(String nombre, double precio, int cantidad) {
  if (nombre == null || nombre.trim().isEmpty()
          || precio <= 0 || cantidad < 0) {
   throw new IllegalArgumentException("Datos inválidos.");
  }

  this.nombre = nombre.trim();
  this.precio = precio;
  this.cantidad = cantidad;
 }

 public boolean descontar(int unidades) {
  if (unidades <= 0 || unidades > cantidad) {
   return false;
  }

  cantidad -= unidades;
  return true;
 }

 @Override
 public String toString() {
  return "ID: " + id
          + " | " + nombre
          + " | Precio: $" + String.format("%.2f", precio)
          + " | Existencias: " + cantidad;
 }
}
