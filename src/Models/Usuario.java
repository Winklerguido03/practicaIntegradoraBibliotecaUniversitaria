package Models;

import java.util.ArrayList;
import java.util.List;

public class Usuario {

  private int id;
  private String nombre;
  private List<Prestamo> historial = new ArrayList<>();

 public Usuario(int id,String nombre){
   this.id=id;
   this.nombre=nombre;
 }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public List<Prestamo> getHistorial() {

   return historial;
  }

  public void setHistorial(List<Prestamo> historial) {
    this.historial = historial;
  }

  @Override
  public String toString() {
    return "Usuario:" +
        "id=" + id +
        ", nombre='" + nombre + '\'' +
        ", historialDePrestamos='" + getHistorial() + '\'';
  }
}
