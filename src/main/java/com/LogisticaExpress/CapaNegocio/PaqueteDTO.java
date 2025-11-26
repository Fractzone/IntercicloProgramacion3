package com.LogisticaExpress.CapaNegocio;

import com.LogisticaExpress.CapaEntity.PrioridadPaquete;

public record PaqueteDTO(String TrackingID, Double Peso, Boolean EsFragril, PrioridadPaquete prioridad) {
}
