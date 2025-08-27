package Models;

public class Prestamo {

  private Libro libro;
  private Usuario usuario;
  private String fechaDePrestamo;
  private String fechaDeDevolucion;

  public Prestamo(Libro libro,Usuario usuario,String fechaDePrestamo,String fechaDeDevolucion){
    this.libro=libro;
    this.usuario=usuario;
    this.fechaDePrestamo=fechaDePrestamo;
  }

  public Libro getLibro() {
    return libro;
  }

  public void setLibro(Libro libro) {
    this.libro = libro;
  }

  public Usuario getUsuario() {
    return usuario;
  }

  public void setUsuario(Usuario usuario) {
    this.usuario = usuario;
  }

  public String getFechaDePrestamo() {
    return fechaDePrestamo;
  }

  public void setFechaDePrestamo(String fechaDePrestamo) {
    this.fechaDePrestamo = fechaDePrestamo;
  }

  public String getFechaDeDevolucion() {
    return fechaDeDevolucion;
  }

  public void setFechaDeDevolucion(String fechaDeDevolucion) {
    this.fechaDeDevolucion = fechaDeDevolucion;
  }

  @Override
  public String toString() {
    return "Prestamo:" +
        "libro=" + libro +
        ", usuario=" + usuario +
        ", fechaDePrestamo='" + fechaDePrestamo + '\'' +
        ", fechaDeDevolucion='" + fechaDeDevolucion + '\'';
  }
}
