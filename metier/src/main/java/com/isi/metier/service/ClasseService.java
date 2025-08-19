package com.isi.metier.service;

import com.isi.metier.dto.ClasseDTO;

import java.util.List;

public interface ClasseService {
    List<ClasseDTO> getAllClasses();

    ClasseDTO getClasseById(int id);

    int createClasse(ClasseDTO dto);

    boolean updateClasse(ClasseDTO dto);

    boolean deleteClasse(int id);

    List<ClasseDTO> getClassesBySector(int sectorId);
}
