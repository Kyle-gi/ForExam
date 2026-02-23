package es.iesquevedo.dao;

import es.iesquevedo.modelo.Alquiler;

import java.util.List;

public interface AlquilerDao {
    List<Alquiler> getAll();
    Alquiler getById(int id);
    Alquiler save(Alquiler Alquiler);
}
