/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package View;

import Controller.ConsultaController;
import Model.Consulta;
import Model.Veterinario;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author jg235
 */
public class TelaVeterinario extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaVeterinario.class.getName());

    
    JFrame tAnterior = new JFrame();
    Consulta cons = new Consulta();
    Veterinario v = new Veterinario();
    
    public TelaVeterinario(JFrame t, Model.Veterinario loginv) {
        initComponents();
        tAnterior = t;
        tAnterior.setVisible(false);
        
        v = loginv;
        
        lblNome.setText(v.getNome());
        
        DAO.ConsultaDAO dao = new DAO.ConsultaDAO();

            ArrayList<Model.Consulta> consultas = dao.listar();

            DefaultTableModel dtm = (DefaultTableModel) tblConsultas.getModel();

            // Limpa todas as linhas da tabela
            dtm.setRowCount(0);

            // Percorre a lista de consultas
            for (Model.Consulta consulta : consultas) {

                dtm.addRow(new Object[]{
                    consulta.getId(),
                    consulta.getCliente().getNome(),
                    consulta.getAnimal().getNome(),
                    consulta.getAnimal().getEspecie(),
                    consulta.getAnimal().getRaca(),
                    consulta.getAnimal().getPeso(),
                    consulta.getAnimal().getPorte(),
                    consulta.getAnimal().getIdade(),
                    consulta.getAnimal().getSexo(),
                    consulta.getDescricao(),
                    consulta.getDiagnostico(),
                    consulta.getValor(),
                    consulta.getStatus()
                });
            }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel4 = new javax.swing.JLabel();
        lblNome = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblConsultas = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        btnRealizarConsulta = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        btnHistoricoConsultas = new javax.swing.JButton();
        btnVoltar = new javax.swing.JToggleButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel4.setText("Olá");

        lblNome.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblNome.setText("\"nome\"");

        tblConsultas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID Consulta", "Cliente", "Animal", "Especie", "Raça", "Peso", "Porte", "Idade", "Sexo", "Descrição", "Diagnóstico", "Valor", "Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Double.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Double.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblConsultas);

        jLabel1.setText("Consultas pendentes");

        btnRealizarConsulta.setText("Realizar consulta");
        btnRealizarConsulta.addActionListener(this::btnRealizarConsultaActionPerformed);

        jLabel3.setText("Selecione uma consulta para ");

        btnHistoricoConsultas.setText("Histórico de consultas");
        btnHistoricoConsultas.addActionListener(this::btnHistoricoConsultasActionPerformed);

        btnVoltar.setText("Voltar");
        btnVoltar.addActionListener(this::btnVoltarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(lblNome, javax.swing.GroupLayout.PREFERRED_SIZE, 335, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addComponent(jLabel3)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(379, 379, 379)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(62, 62, 62)
                .addComponent(btnRealizarConsulta)
                .addGap(112, 112, 112)
                .addComponent(btnHistoricoConsultas)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 404, Short.MAX_VALUE)
                .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(157, 157, 157))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(lblNome))
                .addGap(31, 31, 31)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRealizarConsulta)
                    .addComponent(btnHistoricoConsultas)
                    .addComponent(btnVoltar))
                .addContainerGap(203, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        new LoginVeterinario(this).setVisible(true);
    }//GEN-LAST:event_btnVoltarActionPerformed

    private void btnHistoricoConsultasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHistoricoConsultasActionPerformed
        new TelaHistorico(this, v).setVisible(true);
    }//GEN-LAST:event_btnHistoricoConsultasActionPerformed

    private void btnRealizarConsultaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRealizarConsultaActionPerformed
        
        int linhaClicada = tblConsultas.getSelectedRow();
        cons.setId(Integer.parseInt(tblConsultas.getValueAt(linhaClicada, 0).toString()));
        ConsultaController cc = new ConsultaController();
        cons = cc.consultar(cons.getId());
        
        JOptionPane.showMessageDialog(rootPane, "Atualizando consulta!");
        
        JOptionPane.showConfirmDialog(rootPane, "Consulta selecionada: \n\nCliente: " + cons.getCliente().getNome() + 
                "\nAnimal: " + cons.getAnimal().getNome() +
                "\nDescrição: " + cons.getDescricao());
        
        double valor = Double.parseDouble(JOptionPane.showInputDialog(rootPane, "Digite o valor da consulta: "));
        
        int resp = JOptionPane.showConfirmDialog(rootPane, "A consulta foi finalizada?");
        String status;
        String diag;
        if(resp == 0){
             status = "Finalizada";
             diag = JOptionPane.showInputDialog(rootPane, "Digite o diagnóstico da consulta: ");
        } else if (resp == 1) {
             status = "Em andamento";
             diag = null;
        } else {
            status = cons.getStatus();
            diag = null;
        }
        
        resp = JOptionPane.showConfirmDialog(rootPane, "Confirme: \n\nID Consulta: " + cons.getId() + 
                "\nValor: " + valor +
                "\nDescrição: " + cons.getDescricao() +
                "\nDiagnóstico: " + diag +
                "\nStatus atual: " + status);
        
        if(resp == 0){
            Model.Consulta co = cons;
            co.setDiagnostico(diag);
            co.setStatus(status);
            co.setValor(valor);
            co.setVeterinario(v);
            
            Controller.ConsultaController consc = new Controller.ConsultaController();
            consc.editar(co);
            
            DAO.ConsultaDAO dao = new DAO.ConsultaDAO();

            ArrayList<Model.Consulta> consultas = dao.listar();

            DefaultTableModel dtm = (DefaultTableModel) tblConsultas.getModel();

            // Limpa todas as linhas da tabela
            dtm.setRowCount(0);

            // Percorre a lista de consultas
            for (Model.Consulta consulta : consultas) {

                dtm.addRow(new Object[]{
                    consulta.getId(),
                    consulta.getCliente().getNome(),
                    consulta.getAnimal().getNome(),
                    consulta.getAnimal().getEspecie(),
                    consulta.getAnimal().getRaca(),
                    consulta.getAnimal().getPeso(),
                    consulta.getAnimal().getPorte(),
                    consulta.getAnimal().getIdade(),
                    consulta.getAnimal().getSexo(),
                    consulta.getDescricao(),
                    consulta.getDiagnostico(),
                    consulta.getValor(),
                    consulta.getStatus()
                });
            }
        }
        
        
    }//GEN-LAST:event_btnRealizarConsultaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHistoricoConsultas;
    private javax.swing.JButton btnRealizarConsulta;
    private javax.swing.JToggleButton btnVoltar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblNome;
    private javax.swing.JTable tblConsultas;
    // End of variables declaration//GEN-END:variables
}
