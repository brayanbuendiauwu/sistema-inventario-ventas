# Sistema de gestión de inventario y ventas

Proyecto académico desarrollado colaborativamente en Java
para la gestión de productos, control de existencias
y registro de ventas mediante una aplicación de consola.

## Integrantes

- Cristian Daniel Arrieta
- Brayan David Buendía

## Requisitos

- Java JDK 17 o superior.
- IntelliJ IDEA o un entorno compatible con Java.

## Funcionalidades

- HU-01: Registrar productos.
- HU-02: Consultar productos.
- HU-03: Actualizar productos.
- HU-04: Registrar ventas.
- HU-05: Consultar historial de ventas.

## Estructura del proyecto

- Main.java: Gestiona el menú principal, las validaciones
  y las operaciones del sistema.
- Producto.java: Representa los productos y administra
  las existencias disponibles.
- Venta.java: Almacena la información de cada venta realizada.

## Instrucciones de ejecución

1. Clonar el repositorio.
2. Abrir el proyecto en IntelliJ IDEA.
3. Configurar el JDK correspondiente.
4. Abrir el archivo Main.java ubicado en
   src/main/java/com/grupo/inventario/.
5. Ejecutar el método main.
6. Seleccionar la operación deseada en el menú de consola.

## Almacenamiento de datos

El sistema utiliza colecciones en memoria para almacenar
los productos y las ventas durante la ejecución del programa.
Los datos se reinician al cerrar la aplicación.
