package com.LogisticaExpress.CapaNegocio;

import com.LogisticaExpress.CapaDatos.IRepository;
import com.LogisticaExpress.CapaEntity.Paquete;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class Service {

    private final IRepository<Paquete> repoPaquetes;
    private final int MI_APELLIDO_LEN = "anazco".length();

    public Service(IRepository<Paquete> repoPaquetes) {
        this.repoPaquetes = repoPaquetes;
    }

    public void guardarPaquete(PaqueteDTO paqueteDTO){
        Paquete paquete = toEntity(paqueteDTO);
        if(paquete.getStringID().isEmpty()) throw new IllegalArgumentException();
        if(paquete.getPeso() < 0) throw new IllegalArgumentException();
        repoPaquetes.guardar(paquete);
    }

    public List<PaqueteDTO> listarPaquetes(){
        return repoPaquetes.listar().stream().map(this::toDTO).toList();
    }

    public Double calcularCosteEnvio(PaqueteDTO paquete){
        Double pesoPaquete = paquete.Peso();
        return (pesoPaquete * 10) + (MI_APELLIDO_LEN * 5);
    }

    private Paquete toEntity(PaqueteDTO paquete){
        return new Paquete(paquete.TrackingID(), paquete.Peso(), paquete.EsFragril(), paquete.prioridad());
    }

    private PaqueteDTO toDTO(Paquete paquete){
        return new PaqueteDTO(paquete.getStringID(), paquete.getPeso(), paquete.getEsFragil(), paquete.getPrioridad());
    }
}
