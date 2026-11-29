package com.grupo.inventario;

import java.util.*;

public class Main {

 private static final Scanner sc = new Scanner(System.in);
 private static final List<Producto> productos = new ArrayList<>();
 private static final List<Venta> ventas = new ArrayList<>();
 private static int id = 1;

 public static void main(String[] args) {

  boolean seguir = true;

  System.out.println("=== SISTEMA DE INVENTARIO Y VENTAS ===");

  while (seguir) {

   System.out.println("\n1. Registrar producto");
   System.out.println("2. Consultar productos");
   System.out.println("3. Actualizar producto");
   System.out.println("4. Registrar venta");
   System.out.println("5. Consultar ventas");
   System.out.println("0. Salir");

   int op = entero("Seleccione: ");

   switch (op) {
    case 1 -> registrar();
    case 2 -> listar();
    case 3 -> actualizar();
    case 4 -> vender();
    case 5 -> verVentas();
    case 0 -> seguir = false;
    default -> System.out.println("Opción no válida.");
   }
  }

  System.out.println("Hasta pronto.");
 }

 private static int entero(String m) {

  while (true) {
   System.out.print(m);

   try {
    return Integer.parseInt(sc.nextLine().trim());
   } catch (Exception e) {
    System.out.println("Ingrese un entero válido.");
   }
  }
 }

 private static double decimal(String m) {

  while (true) {
   System.out.print(m);

   try {
    return Double.parseDouble(
            sc.nextLine().trim().replace(",", ".")
    );
   } catch (Exception e) {
    System.out.println("Ingrese un número válido.");
   }
  }
 }

 private static Producto buscar(int n) {

  return productos.stream()
          .filter(p -> p.getId() == n)
          .findFirst()
          .orElse(null);
 }

 // HISTORIA 1: REGISTRAR PRODUCTOS
 private static void registrar() {

  System.out.print("Nombre: ");
  String n = sc.nextLine().trim();

  double p = decimal("Precio: ");
  int c = entero("Cantidad: ");

  if (n.isEmpty() || p <= 0 || c < 0) {
   System.out.println("Datos no válidos.");
   return;
  }

  productos.add(new Producto(id++, n, p, c));

  System.out.println("Producto registrado.");
 }

 // HISTORIA 2: CONSULTAR PRODUCTOS

 private static void listar() {

  System.out.println("\n========== LISTA DE PRODUCTOS ==========");

  if (productos.isEmpty()) {
   System.out.println("No hay productos registrados.");
   return;
  }

  System.out.printf("%-8s %-20s %-15s %-12s%n",
          "ID", "NOMBRE", "PRECIO", "EXISTENCIAS");

  System.out.println("-------------------------------------------------------");

  for (Producto p : productos) {
   System.out.printf("%-8d %-20s $%-14.2f %-12d%n",
           p.getId(),
           p.getNombre(),
           p.getPrecio(),
           p.getCantidad());
  }

  System.out.println("-------------------------------------------------------");
  System.out.println("Total de productos registrados: " + productos.size());
 }



 // HISTORIA 3: ACTUALIZAR PRODUCTOS
 private static void actualizar() {

  System.out.println("\n========== ACTUALIZAR PRODUCTO ==========");

  if (productos.isEmpty()) {
   System.out.println("No hay productos registrados.");
   return;
  }

  listar();

  int idProducto = entero("ID del producto que desea actualizar: ");
  Producto p = buscar(idProducto);

  if (p == null) {
   System.out.println("Producto no encontrado.");
   return;
  }

  System.out.println("\nProducto seleccionado: " + p);

  System.out.print("Nuevo nombre: ");
  String nombre = sc.nextLine().trim();

  double precio = decimal("Nuevo precio: ");
  int cantidad = entero("Nueva cantidad: ");

  if (nombre.isEmpty() || precio <= 0 || !Double.isFinite(precio)
          || cantidad < 0) {
   System.out.println("Datos no válidos. No se realizaron cambios.");
   return;
  }

  p.actualizar(nombre, precio, cantidad);

  System.out.println("Producto actualizado correctamente.");
  System.out.println("Datos actualizados: " + p);
 }

// HISTORIA 4: REGISTRAR VENTAS
private static void vender() {

    System.out.println("\n========== REGISTRAR VENTA ==========");

    if (productos.isEmpty()) {
        System.out.println("No hay productos registrados.");
        return;
    }

    listar();

    Producto p = buscar(entero("ID del producto: "));

    if (p == null) {
        System.out.println("Producto no encontrado.");
        return;
    }

    int unidades = entero("Unidades a vender: ");

    if (unidades <= 0) {
        System.out.println("La cantidad debe ser mayor a cero.");
        return;
    }

    if (unidades > p.getCantidad()) {
        System.out.println("Existencias insuficientes.");
        return;
    }

    double total = p.getPrecio() * unidades;

    if (!Double.isFinite(total) || total <= 0) {
        System.out.println("Importe de venta inválido.");
        return;
    }

    System.out.println("\n========== RESUMEN DE VENTA ==========");
    System.out.println("Producto: " + p.getNombre());
    System.out.println("Unidades: " + unidades);
    System.out.printf("Precio unitario: $%.2f%n", p.getPrecio());
    System.out.printf("Total: $%.2f%n", total);

    System.out.print("¿Confirmar venta? (S/N): ");
    String confirmar = sc.nextLine().trim();

    if (!confirmar.equalsIgnoreCase("S")) {
        System.out.println("Venta cancelada.");
        return;
    }

    if (!p.descontar(unidades)) {
        System.out.println("No fue posible realizar la venta.");
        return;
    }

    ventas.add(new Venta(p.getNombre(), unidades, total));

    System.out.println("\nVenta registrada correctamente.");
    System.out.printf("Total: $%.2f%n", total);
    System.out.println("Existencias restantes: " + p.getCantidad());
}

 // HISTORIA 5: CONSULTAR HISTORIAL DE VENTAS
private static void verVentas() {

    System.out.println("\n========== HISTORIAL DE VENTAS ==========");

    if (ventas.isEmpty()) {
        System.out.println("No hay ventas registradas.");
        return;
    }

    long totalUnidades = 0;
    double totalIngresos = 0;

    System.out.printf("%-18s %-20s %-10s %15s%n",
            "FECHA", "PRODUCTO", "UNIDADES", "TOTAL");

    System.out.println("-".repeat(68));

    for (Venta v : ventas) {

        System.out.printf("%-18s %-20s %-10d $%14.2f%n",
                v.getFecha(),
                v.getProducto(),
                v.getUnidades(),
                v.getTotal());

        totalUnidades += v.getUnidades();
        totalIngresos += v.getTotal();
    }

    System.out.println("-".repeat(68));

    System.out.println("Total de ventas: " + ventas.size());
    System.out.println("Unidades vendidas: " + totalUnidades);
    System.out.printf("Ingresos acumulados: $%.2f%n", totalIngresos);
}
}
