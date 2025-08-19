package com.isi.metier.mapper;

import com.isi.metier.dto.SectorDTO;
import com.isi.metier.entity.Sector;

public class SectorMapper {
    public static SectorDTO toDTO(Sector s) {
        return s == null ? null : new SectorDTO(s.getId(), s.getName());
    }

    public static Sector toEntity(SectorDTO dto) {
        return dto == null ? null : new Sector(dto.getId(), dto.getName());
    }
}
