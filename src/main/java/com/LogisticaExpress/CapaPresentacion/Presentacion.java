package com.LogisticaExpress.CapaPresentacion;

import com.LogisticaExpress.CapaNegocio.PaqueteDTO;
import com.LogisticaExpress.CapaNegocio.Service;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class Presentacion extends JFrame {
    private JPanel contentPane;
    private JButton formularioButton;
    private JButton tablaButton;

    private final Service appService;

    public Presentacion(Service appService) {
        this.appService = appService;

        setLocationRelativeTo(null);
        setContentPane(contentPane);
        setTitle("Examen de Diego Anazco");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();

        formularioButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Formulario formulario = new Formulario(appService);
                formulario.setVisible(true);
            }
        });

        tablaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ImprimirPaquetesTerminal();
                Tabla tabla = new Tabla(appService);
                tabla.setVisible(true);
            }
        });
    }

    //No se si alcanze a implementar la tabla asi que ademas de que se habre hago un print en terminal, para que se vea que si funciona
    private void ImprimirPaquetesTerminal(){
        System.out.println("Lista de Paquetes");
        List<PaqueteDTO> paquetes = appService.listarPaquetes();
        if(paquetes.isEmpty()){
            System.out.println("No hay paquetes registrados");
        }else {
            paquetes.forEach(paquete ->{
                System.out.println("TrackingID: " + paquete.TrackingID() +
                                    ", Peso: " + paquete.Peso() +
                                    ", Es fragil: " + paquete.EsFragril() +
                                    ", Prioidad: " + paquete.prioridad() +
                                    ", Precio envio: " + appService.calcularCosteEnvio(paquete));
            });
        }
    }
}


