/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package View;

import Model.Cliente;
import Model.Veterinario;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author jg235
 */
public class TelaHistorico extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaHistorico.class.getName());

    
    JFrame tAnterior = new JFrame();
    Veterinario v;
    public TelaHistorico(JFrame t, Veterinario loginv) {
        initComponents();
        tAnterior = t;
        tAnterior.setVisible(false);
        
        v = loginv;
        lblNome.setText(v.getNome());
        
        DAO.ConsultaDAO dao = new DAO.ConsultaDAO();

        ArrayList<Model.Consulta> consultas = dao.listarParaVeterinario(v.getId());

        DefaultTableModel dtm = (DefaultTableModel) tblHistorico.getModel();

        // Limpa todas as linhas da tabela
        dtm.setRowCount(0);

        // Percorre a lista de clientes
        for (Model.Consulta consulta : consultas) {

            dtm.addRow(new Object[]{
                consulta.getId(),
                consulta.getCliente().getNome(),
                consulta.getVeterinario().getNome(),
                consulta.getAnimal().getNome(),
                consulta.getAnimal().getEspecie(),
                consulta.getDescricao(),
                consulta.getDiagnostico(),
                consulta.getStatus()
            });
        }
    }
    
    Cliente c;
    public TelaHistorico(JFrame t, Cliente loginc) {
        initComponents();
        tAnterior = t;
        tAnterior.setVisible(false);
        
        c = loginc;
        lblNome.setText(c.getNome());
        
        DAO.ConsultaDAO dao = new DAO.ConsultaDAO();

        ArrayList<Model.Consulta> consultas = dao.listarParaCliente(c.getId());

        DefaultTableModel dtm = (DefaultTableModel) tblHistorico.getModel();

        // Limpa todas as linhas da tabela
        dtm.setRowCount(0);

        // Percorre a lista de clientes
        for (Model.Consulta consulta : consultas) {

            dtm.addRow(new Object[]{
                consulta.getId(),
                consulta.getCliente().getNome(),
                consulta.getVeterinario().getNome(),
                consulta.getAnimal().getNome(),
                consulta.getAnimal().getEspecie(),
                consulta.getDescricao(),
                consulta.getDiagnostico(),
                consulta.getStatus()
            });
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        tblHistorico = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jToggleButton1 = new javax.swing.JToggleButton();
        lblNome = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        tblHistorico.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID Consulta", "Cliente", "Veterinario", "Animal", "Especie", "Descrição", "Diagnóstico", "Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tblHistorico);

        jLabel2.setText("Histórico de consultas de");

        jToggleButton1.setText("Voltar");
        jToggleButton1.addActionListener(this::jToggleButton1ActionPerformed);

        lblNome.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblNome.setText("nome");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(286, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(lblNome, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(265, 265, 265))
            .addGroup(layout.createSequentialGroup()
                .addGap(368, 368, 368)
                .addComponent(jToggleButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                    .addContainerGap(16, Short.MAX_VALUE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 811, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(30, 30, 30)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(lblNome))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 265, Short.MAX_VALUE)
                .addComponent(jToggleButton1)
                .addGap(75, 75, 75))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(52, 52, 52)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(116, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jToggleButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton1ActionPerformed
        if(v != null){
            new TelaVeterinario(this, v).setVisible(true);
        } 
        else if (c != null) {
            new TelaCliente(this, c).setVisible(true);
        }
    }//GEN-LAST:event_jToggleButton1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JToggleButton jToggleButton1;
    private javax.swing.JLabel lblNome;
    private javax.swing.JTable tblHistorico;
    // End of variables declaration//GEN-END:variables
}
