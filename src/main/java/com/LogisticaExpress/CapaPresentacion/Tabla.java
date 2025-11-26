package com.LogisticaExpress.CapaPresentacion;

import com.LogisticaExpress.CapaNegocio.PaqueteDTO;
import com.LogisticaExpress.CapaNegocio.Service;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

public class Tabla extends JDialog {
    private JTable TablaDatos;
    private JPanel contentPane;

    private final Service appService;

    public Tabla(Service appService) {
        this.appService = appService;

        setLocationRelativeTo(null);
        setContentPane(contentPane);
        setTitle("Examen de Diego Anazco");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        pack();

        String[] columnas = {"Tracking ID", "Descripcion", "Peso (kg)", "Prioridad"};

    }
}


