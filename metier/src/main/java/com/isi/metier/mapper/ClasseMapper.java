package com.isi.metier.mapper;

import com.isi.metier.dto.ClasseDTO;
import com.isi.metier.entity.Classe;

public class ClasseMapper {
    public static ClasseDTO toDTO(Classe c) {
        return c == null ? null : new ClasseDTO(c.getId(), c.getName(), c.getSectorId());
    }

    public static Classe toEntity(ClasseDTO dto) {
        return dto == null ? null : new Classe(dto.getId(), dto.getName(), dto.getSectorId());
    }
}
