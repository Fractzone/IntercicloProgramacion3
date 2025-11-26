package com.LogisticaExpress;

import com.LogisticaExpress.CapaDatos.IRepository;
import com.LogisticaExpress.CapaDatos.RepositoryImp;
import com.LogisticaExpress.CapaEntity.Paquete;
import com.LogisticaExpress.CapaNegocio.Service;
import com.LogisticaExpress.CapaPresentacion.Presentacion;

public class Main {
    static void main() {
        //Hago inversion de dependencias
        IRepository<Paquete> repoPaquetes = new RepositoryImp<>();
        Service appService = new Service(repoPaquetes);
        //Llamo a vista y presento
        Presentacion vista = new Presentacion(appService);
        vista.setVisible(true);
    }
}
