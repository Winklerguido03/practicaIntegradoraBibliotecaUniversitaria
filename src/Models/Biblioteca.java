package Models;

import Enums.Categoria;
import Enums.Estado;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Biblioteca {

  private Set<Usuario> usuariosRegistrados =new HashSet<>();
  private Map<String, Libro> catalogo = new HashMap<>();
  private Map<String, Set<Libro>> librosPorCategoria = new HashMap<>();

  public Biblioteca(){}

  public Map<String, Libro> getCatalogo() {
    return catalogo;
  }

  public void setCatalogo(Map<String, Libro> catalogo) {
    this.catalogo = catalogo;
  }

  public Set<Usuario> getUsuariosRegistrados() {
    return usuariosRegistrados;
  }

  public void setUsuariosRegistrados(Set<Usuario> usuariosRegistrados) {
    this.usuariosRegistrados = usuariosRegistrados;
  }

  public Map<String, Set<Libro>> getLibrosPorCategoria() {
    return librosPorCategoria;
  }

  public void setLibrosPorCategoria(Map<String, Set<Libro>> librosPorCategoria) {
    this.librosPorCategoria = librosPorCategoria;
  }

  public void agregarLibro(Libro libro) {
    catalogo.put(libro.getISBN(), libro);
  }

  public Libro buscarLibro(String isbn) {
    return catalogo.get(isbn);
  }

  public void registrarUsuario(Usuario nombreUsuario){
    Set<Usuario> usuariosRegistrados = new HashSet<>();
    usuariosRegistrados.add(nombreUsuario);
  }

  public void mostrarLibrosDisponibles(){
    System.out.println("\nLIBROS DISPONIBLES:");
    for (Map.Entry<String, Libro> libro : catalogo.entrySet()) {
      if (libro.getValue().getEstado() == Estado.DISPONIBLE) {

        System.out.println("\nISBN: " + libro.getKey());

        System.out.println("Titulo: " + libro.getValue().getTitulo());
      }
    }
  }

  public void mostrarLibrosPorCategorias(){
    System.out.println("\nMOSTRANDO LIBROS POR CATEGORIA:");

    for (Categoria categoria: Categoria.values()) {
      System.out.println("\n"+categoria);

      for (Map.Entry<String, Libro> libro : catalogo.entrySet()) {
        if (libro.getValue().getCategoria() == categoria) {
          System.out.println("ISBN: " + libro.getKey());
          System.out.println("Titulo: " + libro.getValue().getTitulo());
        }
      }

    }


  }

}

