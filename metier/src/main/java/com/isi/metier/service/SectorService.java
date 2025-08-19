package com.isi.metier.service;

import com.isi.metier.dto.SectorDTO;

import java.util.List;

public interface SectorService {
    List<SectorDTO> getAllSectors();

    SectorDTO getSectorById(int id);

    int createSector(SectorDTO dto);

    boolean updateSector(SectorDTO dto);

    boolean deleteSector(int id);
}
