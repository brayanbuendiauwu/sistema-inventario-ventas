package com.grupo.inventario;
import java.time.LocalDateTime; import java.time.format.DateTimeFormatter;
public class Venta {
 private final String producto; private final int unidades; private final double total; private final LocalDateTime fecha=LocalDateTime.now();
 public Venta(String p,int u,double t){producto=p;unidades=u;total=t;}
 public String toString(){return fecha.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))+" | "+producto+" | Unidades: "+unidades+" | Total: $"+String.format("%.2f",total);}
}
