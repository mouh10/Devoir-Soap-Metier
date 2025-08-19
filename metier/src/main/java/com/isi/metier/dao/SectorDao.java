package com.isi.metier.dao;

import com.isi.metier.entity.Sector;
import java.util.List;

public interface SectorDao {
    List<Sector> findAll();
    Sector findById(int id);
    int create(Sector sector);
    boolean update(Sector sector);
    boolean delete(int id);
}
