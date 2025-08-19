package com.isi.metier.entity;

public class Classe {
    private Integer id;
    private String name;
    private Integer sectorId;

    public Classe() {
    }

    public Classe(Integer id, String name, Integer sectorId) {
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
