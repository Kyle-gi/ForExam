package es.iesquevedo.dao;
import es.iesquevedo.modelo.Pelicula;
import java.util.List;


public interface PeliculaDao {
    List<Pelicula> getAll();
    Pelicula getById(int id);
    Pelicula save(Pelicula pelicula);
}
