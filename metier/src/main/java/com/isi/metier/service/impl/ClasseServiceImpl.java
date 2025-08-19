package com.isi.metier.service.impl;

import com.isi.metier.dao.ClasseDao;
import com.isi.metier.dao.impl.ClasseDaoImpl;
import com.isi.metier.dto.ClasseDTO;
import com.isi.metier.entity.Classe;
import com.isi.metier.exception.NotFoundException;
import com.isi.metier.mapper.ClasseMapper;
import com.isi.metier.service.ClasseService;

import java.util.List;
import java.util.stream.Collectors;

public class ClasseServiceImpl implements ClasseService {
    private final ClasseDao classeDao = new ClasseDaoImpl();

    @Override
    public List<ClasseDTO> getAllClasses() {
        return classeDao.findAll().stream().map(ClasseMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public ClasseDTO getClasseById(int id) {
        Classe c = classeDao.findById(id);
        if (c == null) throw new NotFoundException("Classe not found with id " + id);
        return ClasseMapper.toDTO(c);
    }

    @Override
    public int createClasse(ClasseDTO dto) {
        return classeDao.create(ClasseMapper.toEntity(dto));
    }

    @Override
    public boolean updateClasse(ClasseDTO dto) {
        return classeDao.update(ClasseMapper.toEntity(dto));
    }

    @Override
    public boolean deleteClasse(int id) {
        return classeDao.delete(id);
    }

    @Override
    public List<ClasseDTO> getClassesBySector(int sectorId) {
        return classeDao.findBySectorId(sectorId).stream().map(ClasseMapper::toDTO).collect(Collectors.toList());
    }
}
