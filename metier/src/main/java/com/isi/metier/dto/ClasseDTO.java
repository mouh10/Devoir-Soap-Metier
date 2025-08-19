package com.isi.metier.dto;

public class ClasseDTO {
    private Integer id;
    private String name;
    private Integer sectorId;

    public ClasseDTO() {
    }

    public ClasseDTO(Integer id, String name, Integer sectorId) {
        this.id = id;
        this.name = name;
        this.sectorId = sectorId;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getSectorId() {
        return sectorId;
    }

    public void setSectorId(Integer sectorId) {
        this.sectorId = sectorId;
    }
}
