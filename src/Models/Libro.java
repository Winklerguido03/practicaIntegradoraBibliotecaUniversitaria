package Models;

import Enums.Categoria;
import Enums.Estado;
import Exceptions.LibroNoDisponibleException;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

public class Libro implements Prestable,Reservable{

  private String ISBN;
  private String titulo;
  private String autor;
  private Categoria categoria;
  private Estado estado;
  private Queue<Usuario> listaEspera = new ArrayDeque<>();

  public Libro(String ISBN,String titulo,String autor,Categoria categoria,Estado estado){
    this.ISBN=ISBN;
    this.titulo=titulo;
    this.autor=autor;
    this.categoria=categoria;
    this.estado=estado;
  }

  public String getISBN() {
    return ISBN;
  }

  public void setISBN(String ISBN) {
    this.ISBN = ISBN;
  }

  public String getTitulo() {
    return titulo;
  }

  public void setTitulo(String titulo) {
    this.titulo = titulo;
  }

  public String getAutor() {
    return autor;
  }

  public void setAutor(String autor) {
    this.autor = autor;
  }

  public Categoria getCategoria() {
    return categoria;
  }

  public void setCategoria(Categoria categoria) {
    this.categoria = categoria;
  }

  public Estado getEstado() {
    return estado;
  }

  public void setEstado(Estado estado) {
    this.estado = estado;
  }

  public Queue<Usuario> getListaEspera() {
    return listaEspera;
  }

  public void setListaEspera(Queue<Usuario> listaEspera) {
    this.listaEspera = listaEspera;
  }

  @Override
  public String toString() {
    return "Libro:" +
        "ISBN=" + ISBN +
        ", titulo='" + titulo + '\'' +
        ", autor='" + autor + '\'' +
        ", categoria='" + categoria + '\'' +
        ", estado=" + estado;
  }


  @Override
  public void prestarLibro(Usuario usuario)throws LibroNoDisponibleException{
      if (estado == Estado.PRESTADO){
        throw new LibroNoDisponibleException("El libro "+getTitulo()+" ya está prestado"
                                             +"\nLo tiene:"+usuario.getNombre());
      }
  }

  @Override
  public void reservarLibro(Usuario usuario) {
    estado = Estado.DISPONIBLE;
    if (!listaEspera.isEmpty()) {
      Usuario siguiente = listaEspera.poll();
      System.out.println("La siguiente persona en la lista de espera para obtener el libro es: " + siguiente.getNombre());
    }
  }
}
