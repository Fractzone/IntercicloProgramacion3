package com.LogisticaExpress.CapaPresentacion;

import com.LogisticaExpress.CapaEntity.PrioridadPaquete;
import com.LogisticaExpress.CapaNegocio.PaqueteDTO;
import com.LogisticaExpress.CapaNegocio.Service;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Formulario extends JDialog {
    private JTextField TrackingID;
    private JTextField Peso;
    private JCheckBox siCheckBox;
    private JComboBox PrioridadBox;
    private JPanel contentPane;
    private JButton agregarButton;

    private final Service appService;

    public Formulario(Service appService) {
        this.appService = appService;

        setLocationRelativeTo(null);
        setContentPane(contentPane);
        setTitle("Examen de Diego Anazco");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        pack();

        DefaultComboBoxModel<PrioridadPaquete> model = new DefaultComboBoxModel<>(PrioridadPaquete.values());
        PrioridadBox.setModel(model);

        agregarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    String idPaquete = TrackingID.getText();
                    Double pesoPaquete = Double.parseDouble(Peso.getText());
                    PrioridadPaquete prioridad = (PrioridadPaquete) PrioridadBox.getSelectedItem();
                    Boolean fragil = siCheckBox.isSelected();

                    PaqueteDTO nuevoPaquete = new PaqueteDTO(idPaquete, pesoPaquete, fragil, prioridad);
                    appService.guardarPaquete(nuevoPaquete);
                    JOptionPane.showMessageDialog(Formulario.this, "Paquete agregado correctamente");

                }catch (Exception ex){
                    JOptionPane.showMessageDialog(Formulario.this, "Error al ingreso");
                }
            }
        });
    }
}
