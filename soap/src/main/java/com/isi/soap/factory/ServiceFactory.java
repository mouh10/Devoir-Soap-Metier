package com.isi.soap.factory;

import com.isi.metier.service.SectorService;
import com.isi.metier.service.ClasseService;
import com.isi.metier.service.impl.SectorServiceImpl;
import com.isi.metier.service.impl.ClasseServiceImpl;

public class ServiceFactory {
    private static final SectorService sectorService = new SectorServiceImpl();
    private static final ClasseService classeService = new ClasseServiceImpl();

    public static SectorService getSectorService() { return sectorService; }
    public static ClasseService getClasseService() { return classeService; }
}
