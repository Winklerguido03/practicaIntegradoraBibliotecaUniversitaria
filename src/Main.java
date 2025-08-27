import Enums.Categoria;
import Enums.Estado;
import Exceptions.LibroNoDisponibleException;
import Models.*;

import java.util.*;

public class Main {
  public static void main(String[] args) {

    Biblioteca biblioteca = new Biblioteca();

    //Usuarios
    Usuario juan = new Usuario(1, "Juan");
    Usuario pedro = new Usuario(2, "Pedro");
    Usuario maria = new Usuario(5, "Maria");
    Usuario marta = new Usuario(8, "Marta");

    //Registrar Usuarios
    biblioteca.registrarUsuario(juan);
    biblioteca.registrarUsuario(pedro);
    biblioteca.registrarUsuario(maria);
    biblioteca.registrarUsuario(marta);

    //Libros
    Libro historiaArgentina = new Libro("978-950-14-2517-5", "Libro de Historia Argentina", "Luis Alberto Romero", Categoria.HISTORIA, Estado.DISPONIBLE);
    Libro matematica2025 = new Libro("978-950-07-3246-6", "Libro de matemática 2025", "Pablo Gonzalez", Categoria.MATEMATICAS, Estado.DISPONIBLE);
    Libro matematicasParaNiños = new Libro("978-950-19-8774-3", "Matemáticas para niños", "Rebeca Nardoni", Categoria.MATEMATICAS, Estado.PRESTADO);
    Libro aprendeAProgramarConJava = new Libro("978-84-567-2376-2", "Aprende a programar con Java", "Alfonso Jimémez Marin", Categoria.PROGRAMACION, Estado.DISPONIBLE);

    //Agregando libros a biblioteca
    biblioteca.agregarLibro(historiaArgentina);
    biblioteca.agregarLibro(matematica2025);
    biblioteca.agregarLibro(matematicasParaNiños);
    biblioteca.agregarLibro(aprendeAProgramarConJava);

    //prestamos de libros
    Prestamo prestamo1 = new Prestamo(aprendeAProgramarConJava, pedro, "22/07/2025", "21/09/2025");
    Prestamo prestamo2 = new Prestamo(matematicasParaNiños, marta, "10/04/2025", "01/09/2025");
    Prestamo prestamo3 = new Prestamo(matematica2025, juan, "10/03/2025", "04/10/2025");

    //personas en lista de espera
    matematicasParaNiños.getListaEspera().add(maria);
    matematicasParaNiños.getListaEspera().add(pedro);

    //busqueda de libro
    biblioteca.buscarLibro("\n978-950-19-8774-3");
    //Lanzamiento de excepción si el libro ya está prestado
    try{
      matematicasParaNiños.prestarLibro(marta);
    } catch (LibroNoDisponibleException lnd) {
      System.out.println("\n"+lnd.getMessage());
    }
    //reservar libro
    matematicasParaNiños.reservarLibro(juan);

    //se muestran los libros
    biblioteca.mostrarLibrosDisponibles();
    //se muestran los libros por categorias
    biblioteca.mostrarLibrosPorCategorias();

  }

}

