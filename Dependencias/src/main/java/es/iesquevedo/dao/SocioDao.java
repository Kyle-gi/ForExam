package es.iesquevedo.dao;
import es.iesquevedo.modelo.Socio;
import java.util.List;

public interface SocioDao {
    List<Socio> getAll();
    Socio getById(int id);
    Socio save(Socio socio);
}
