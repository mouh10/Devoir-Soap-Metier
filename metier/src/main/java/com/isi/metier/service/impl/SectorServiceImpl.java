package com.isi.metier.service.impl;

import com.isi.metier.dao.SectorDao;
import com.isi.metier.dao.impl.SectorDaoImpl;
import com.isi.metier.dto.SectorDTO;
import com.isi.metier.entity.Sector;
import com.isi.metier.exception.NotFoundException;
import com.isi.metier.mapper.SectorMapper;
import com.isi.metier.service.SectorService;

import java.util.List;
import java.util.stream.Collectors;

public class SectorServiceImpl implements SectorService {
    private final SectorDao sectorDao = new SectorDaoImpl();

    @Override
    public List<SectorDTO> getAllSectors() {
        return sectorDao.findAll().stream().map(SectorMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public SectorDTO getSectorById(int id) {
        Sector s = sectorDao.findById(id);
        if (s == null) throw new NotFoundException("Sector not found with id " + id);
        return SectorMapper.toDTO(s);
    }

    @Override
    public int createSector(SectorDTO dto) {
        Sector s = SectorMapper.toEntity(dto);
        return sectorDao.create(s);
    }

    @Override
    public boolean updateSector(SectorDTO dto) {
        Sector s = SectorMapper.toEntity(dto);
        return sectorDao.update(s);
    }

    @Override
    public boolean deleteSector(int id) {
        return sectorDao.delete(id);
    }
}
