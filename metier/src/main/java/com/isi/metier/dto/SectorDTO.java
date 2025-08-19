package com.isi.metier.dto;

public class SectorDTO {
    private Integer id;
    private String name;

    public SectorDTO() {
    }

    public SectorDTO(Integer id, String name) {
        this.id = id;
        this.name = name;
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
}
