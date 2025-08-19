package com.isi.metier.dao;

import com.isi.metier.entity.Classe;
import java.util.List;

public interface ClasseDao {
    List<Classe> findAll();
    Classe findById(int id);
    int create(Classe classe);
    boolean update(Classe classe);
    boolean delete(int id);
    List<Classe> findBySectorId(int sectorId);
}
