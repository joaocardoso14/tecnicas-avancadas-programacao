/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package View;

import Model.Cliente;

import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author jg235
 */
public class LoginCliente extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LoginCliente.class.getName());

    JFrame tAnterior = new JFrame();
    public LoginCliente(JFrame t) {
        initComponents();
        tAnterior = t;
        tAnterior.setVisible(false);
        
        DAO.ClienteDAO dao = new DAO.ClienteDAO();

        ArrayList<Model.Cliente> clientes = dao.listar();

        DefaultTableModel dtm = (DefaultTableModel) tblClientes.getModel();

        // Limpa todas as linhas da tabela
        dtm.setRowCount(0);

        // Percorre a lista de clientes
        for (Cliente cliente : clientes) {

            dtm.addRow(new Object[]{
                cliente.getId(),
                cliente.getNome(),
                cliente.getCpf(),
                cliente.getTelefone(),
                cliente.getEmail(),
                cliente.getEndereco()
            });
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblClientes = new javax.swing.JTable();
        btnLogin = new javax.swing.JButton();
        btnCadastro = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnVoltar = new javax.swing.JToggleButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        tblClientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID Cliente", "Nome", "CPF", "Telefone", "Email", "Endereço"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, true, true, true, true, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblClientes);

        btnLogin.setText("Login");
        btnLogin.addActionListener(this::btnLoginActionPerformed);

        btnCadastro.setText("Cadastrar");
        btnCadastro.addActionListener(this::btnCadastroActionPerformed);

        jLabel1.setText("Selecione um perfil para fazer");

        jLabel2.setText("Caso não tenha uma conta");

        btnVoltar.setText("Voltar");
        btnVoltar.addActionListener(this::btnVoltarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 536, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(78, 78, 78)
                .addComponent(btnLogin)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnCadastro)
                .addGap(90, 90, 90))
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(50, 50, 50))
            .addGroup(layout.createSequentialGroup()
                .addGap(209, 209, 209)
                .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLogin)
                    .addComponent(btnCadastro))
                .addGap(18, 18, 18)
                .addComponent(btnVoltar)
                .addContainerGap(49, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoginActionPerformed
        Model.Cliente c = new Model.Cliente();
        
        int linhaClicada = tblClientes.getSelectedRow();
        c.setId(Integer.parseInt(tblClientes.getValueAt(linhaClicada, 0).toString()));
        c.setNome(tblClientes.getValueAt(linhaClicada, 1).toString());
        c.setCpf(tblClientes.getValueAt(linhaClicada, 2).toString());
        c.setTelefone(tblClientes.getValueAt(linhaClicada, 3).toString());
        c.setEmail(tblClientes.getValueAt(linhaClicada, 4).toString());
        c.setEndereco(tblClientes.getValueAt(linhaClicada, 5).toString());
        new TelaCliente(this, c).setVisible(true);
        
    }//GEN-LAST:event_btnLoginActionPerformed

    private void btnCadastroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastroActionPerformed
        
        String nome = JOptionPane.showInputDialog("Digite seu nome: ");
        String cpf = JOptionPane.showInputDialog("Digite seu CPF: ");
        String tel = JOptionPane.showInputDialog("Digite seu telefone: ");
        String email = JOptionPane.showInputDialog("Digite seu email: ");
        String end = JOptionPane.showInputDialog("Digite seu endereço: ");
        
        int resp = JOptionPane.showConfirmDialog(rootPane, "Confirme: \n\nNome: " + nome + 
                "\nCPF: " + cpf +
                "\nTelefone: " + tel +
                "\nEmail: " + email +
                "\nEndereço: " + end);
        
        if(resp == 0){
            Model.Cliente c = new Model.Cliente();
            c.setNome(nome);
            c.setCpf(cpf);
            c.setTelefone(tel);
            c.setEmail(email);
            c.setEndereco(end);
            
            Controller.ClienteController cc = new Controller.ClienteController();
            cc.cadastrar(c);
            
            DAO.ClienteDAO dao = new DAO.ClienteDAO();

            ArrayList<Model.Cliente> clientes = dao.listar();

            DefaultTableModel dtm = (DefaultTableModel) tblClientes.getModel();

            // Limpa todas as linhas da tabela
            dtm.setRowCount(0);

            // Percorre a lista de clientes
            for (Cliente cliente : clientes) {

                dtm.addRow(new Object[]{
                    cliente.getId(),
                    cliente.getNome(),
                    cliente.getCpf(),
                    cliente.getTelefone(),
                    cliente.getEmail(),
                    cliente.getEndereco()
                });
            }
        }
    }//GEN-LAST:event_btnCadastroActionPerformed

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        new TelaInicial(this).setVisible(true);
    }//GEN-LAST:event_btnVoltarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCadastro;
    private javax.swing.JButton btnLogin;
    private javax.swing.JToggleButton btnVoltar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblClientes;
    // End of variables declaration//GEN-END:variables
}
