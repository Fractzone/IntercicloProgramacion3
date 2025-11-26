package com.LogisticaExpress.CapaEntity;

public class Paquete implements TrackingID{

    private final String TrackingID;
    private Double Peso;
    private Boolean EsFragil;
    private PrioridadPaquete prioridad;

    public Paquete(String trackingID, Double peso, Boolean esFragil, PrioridadPaquete prioridad) {
        TrackingID = trackingID;
        Peso = peso;
        EsFragil = esFragil;
        this.prioridad = prioridad;
    }

    @Override
    public String getStringID() {
        return TrackingID;
    }

    public Double getPeso() {
        return Peso;
    }

    public void setPeso(Double peso) {
        Peso = peso;
    }

    public Boolean getEsFragil() {
        return EsFragil;
    }

    public void setEsFragil(Boolean esFragil) {
        EsFragil = esFragil;
    }

    public PrioridadPaquete getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(PrioridadPaquete prioridad) {
        this.prioridad = prioridad;
    }
}
