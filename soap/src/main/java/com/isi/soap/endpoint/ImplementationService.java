package com.isi.soap.endpoint;

import javax.jws.WebMethod;
import javax.jws.WebService;
import java.util.List;

import com.isi.metier.dto.SectorDTO;
import com.isi.metier.dto.ClasseDTO;
import com.isi.soap.factory.ServiceFactory;
import com.isi.metier.service.SectorService;
import com.isi.metier.service.ClasseService;

@WebService(serviceName = "ImplementationService")
public class ImplementationService {

    private final SectorService sectorService = ServiceFactory.getSectorService();
    private final ClasseService classeService = ServiceFactory.getClasseService();

    // Sector
    @WebMethod
    public List<SectorDTO> getAllSectors() {
        return sectorService.getAllSectors();
    }

    @WebMethod
    public SectorDTO getSectorById(int id) {
        return sectorService.getSectorById(id);
    }

    @WebMethod
    public int createSector(SectorDTO dto) {
        return sectorService.createSector(dto);
    }

    @WebMethod
    public boolean updateSector(SectorDTO dto) {
        return sectorService.updateSector(dto);
    }

    @WebMethod
    public boolean deleteSector(int id) {
        return sectorService.deleteSector(id);
    }

    // Classe
    @WebMethod
    public List<ClasseDTO> getAllClasses() {
        return classeService.getAllClasses();
    }

    @WebMethod
    public ClasseDTO getClasseById(int id) {
        return classeService.getClasseById(id);
    }

    @WebMethod
    public int createClasse(ClasseDTO dto) {
        return classeService.createClasse(dto);
    }

    @WebMethod
    public boolean updateClasse(ClasseDTO dto) {
        return classeService.updateClasse(dto);
    }

    @WebMethod
    public boolean deleteClasse(int id) {
        return classeService.deleteClasse(id);
    }

    @WebMethod
    public List<ClasseDTO> getClassesBySector(int sectorId) {
        return classeService.getClassesBySector(sectorId);
    }
}
