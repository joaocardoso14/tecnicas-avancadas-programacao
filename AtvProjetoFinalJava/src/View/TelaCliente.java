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
public class TelaCliente extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaCliente.class.getName());

    
    JFrame tAnterior = new JFrame();
    Model.Cliente c = new Model.Cliente();
    Model.Animal a = new Model.Animal();
    
    public TelaCliente(JFrame t, Model.Cliente loginc) {
        initComponents();
        tAnterior = t;
        tAnterior.setVisible(false);
        
        c = loginc;
        
        lblNome.setText(c.getNome());
        
        DAO.AnimalDAO dao = new DAO.AnimalDAO();

        ArrayList<Model.Animal> animais = dao.listarParaCliente(c.getId());

        DefaultTableModel dtm = (DefaultTableModel) tblAnimais.getModel();

        // Limpa todas as linhas da tabela
        dtm.setRowCount(0);

        // Percorre a lista de clientes
        for (Model.Animal animal : animais) {

            dtm.addRow(new Object[]{
                animal.getId(),
                animal.getNome(),
                animal.getEspecie(),
                animal.getRaca(),
                animal.getPeso(),
                animal.getPorte(),
                animal.getIdade(),
                animal.getSexo()
            });
        }
    }
    
    public void selecionado(){
        int linhaClicada = tblAnimais.getSelectedRow();
        a.setId(Integer.parseInt(tblAnimais.getValueAt(linhaClicada, 0).toString()));
        a.setNome(tblAnimais.getValueAt(linhaClicada, 1).toString());
        a.setEspecie(tblAnimais.getValueAt(linhaClicada, 2).toString());
        a.setRaca(tblAnimais.getValueAt(linhaClicada, 3).toString());
        a.setPeso(Double.parseDouble(tblAnimais.getValueAt(linhaClicada, 4).toString()));
        a.setPorte(tblAnimais.getValueAt(linhaClicada, 5).toString());
        a.setIdade(Integer.parseInt(tblAnimais.getValueAt(linhaClicada, 6).toString()));
        a.setSexo(tblAnimais.getValueAt(linhaClicada, 7).toString());
        a.setCliente(c);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnAgendarConsulta = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblAnimais = new javax.swing.JTable();
        btnAdicionarAnimal = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        btnEditarAnimal = new javax.swing.JButton();
        btnExcluirAnimal = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        lblNome = new javax.swing.JLabel();
        btnVoltar = new javax.swing.JToggleButton();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        btnAgendarConsulta.setText("Agendar consulta");
        btnAgendarConsulta.addActionListener(this::btnAgendarConsultaActionPerformed);

        tblAnimais.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID Animal", "Nome", "Espécie", "Raça", "Peso", "Porte", "Idade", "Sexo"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Double.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class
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
        jScrollPane1.setViewportView(tblAnimais);

        btnAdicionarAnimal.setText("Adicionar animal");
        btnAdicionarAnimal.addActionListener(this::btnAdicionarAnimalActionPerformed);

        jLabel1.setText("Selecione um animal para");

        btnEditarAnimal.setText("Editar");
        btnEditarAnimal.addActionListener(this::btnEditarAnimalActionPerformed);

        btnExcluirAnimal.setText("Excluir");
        btnExcluirAnimal.addActionListener(this::btnExcluirAnimalActionPerformed);

        jLabel2.setText("ou");

        jLabel3.setText("Animais cadastrados");

        jLabel4.setText("Olá");

        lblNome.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblNome.setText("\"nome\"");

        btnVoltar.setText("Voltar");
        btnVoltar.addActionListener(this::btnVoltarActionPerformed);

        jLabel5.setText("Selecione um animal para");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblNome, javax.swing.GroupLayout.PREFERRED_SIZE, 455, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(btnAgendarConsulta)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 109, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAdicionarAnimal))
                        .addGap(91, 91, 91)
                        .addComponent(btnEditarAnimal)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addComponent(btnExcluirAnimal)
                        .addGap(20, 20, 20))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel5)
                        .addGap(43, 43, 43))))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(206, 206, 206)
                        .addComponent(jLabel3)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(lblNome))
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(52, 52, 52)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEditarAnimal)
                    .addComponent(jLabel2)
                    .addComponent(btnExcluirAnimal)
                    .addComponent(btnAdicionarAnimal)
                    .addComponent(btnAgendarConsulta))
                .addGap(18, 18, 18)
                .addComponent(btnVoltar)
                .addContainerGap(72, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        new LoginCliente(this).setVisible(true);
    }//GEN-LAST:event_btnVoltarActionPerformed

    private void btnAgendarConsultaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgendarConsultaActionPerformed
        selecionado();
        new TelaAgendar(this, c, a).setVisible(true);
    }//GEN-LAST:event_btnAgendarConsultaActionPerformed

    private void btnAdicionarAnimalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdicionarAnimalActionPerformed
        
        String nome = JOptionPane.showInputDialog("Digite o nome do animal: ");
        String especie = JOptionPane.showInputDialog("Digite sua especie: ");
        String raca = JOptionPane.showInputDialog("Digite raça: ");
        double peso = Double.parseDouble(JOptionPane.showInputDialog("Digite seu peso: "));
        String porte = JOptionPane.showInputDialog("Digite porte: ");
        int idade = Integer.parseInt(JOptionPane.showInputDialog("Digite idade: "));
        String sexo = JOptionPane.showInputDialog("Digite e seu sexo: ");
        
        int resp = JOptionPane.showConfirmDialog(rootPane, "Confirme: \n\nNome: " + nome + 
                "\nEspecie: " + especie +
                "\nRaça: " + raca +
                "\nPeso: " + peso +
                "\nPorte: " + porte +
                "\nIdade: " + idade +
                "\nSexo: " + sexo);
        
        if(resp == 0){
            Model.Animal ani = new Model.Animal();
            ani.setNome(nome);
            ani.setEspecie(especie);
            ani.setRaca(raca);
            ani.setPeso(peso);
            ani.setPorte(porte);
            ani.setIdade(idade);
            ani.setSexo(sexo);
            ani.setCliente(c);
            
            Controller.AnimalController ac = new Controller.AnimalController();
            ac.cadastrar(ani);
            
            DAO.AnimalDAO dao = new DAO.AnimalDAO();

            ArrayList<Model.Animal> animais = dao.listarParaCliente(c.getId());

            DefaultTableModel dtm = (DefaultTableModel) tblAnimais.getModel();

            // Limpa todas as linhas da tabela
            dtm.setRowCount(0);

            // Percorre a lista de clientes
            for (Model.Animal animal : animais) {

                dtm.addRow(new Object[]{
                    animal.getId(),
                    animal.getNome(),
                    animal.getEspecie(),
                    animal.getRaca(),
                    animal.getPeso(),
                    animal.getPorte(),
                    animal.getIdade(),
                    animal.getSexo()
                });
            }
        }
    }//GEN-LAST:event_btnAdicionarAnimalActionPerformed

    private void btnEditarAnimalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarAnimalActionPerformed
        selecionado();
        
        JOptionPane.showMessageDialog(rootPane, "EDIÇÃO! Não digite nada para permanecer o mesmo!");
        
        String nome = JOptionPane.showInputDialog(rootPane, "Digite o nome do animal: ", a.getNome());
        String especie = JOptionPane.showInputDialog(rootPane, "Digite sua especie: ", a.getEspecie());
        String raca = JOptionPane.showInputDialog(rootPane, "Digite raça: ", a.getRaca());
        double peso = Double.parseDouble(JOptionPane.showInputDialog(rootPane, "Digite seu peso: ", a.getPeso()));
        String porte = JOptionPane.showInputDialog(rootPane, "Digite porte: ", a.getPorte());
        int idade = Integer.parseInt(JOptionPane.showInputDialog(rootPane, "Digite idade: ", a.getIdade()));
        String sexo = JOptionPane.showInputDialog(rootPane, "Digite e seu sexo: ", a.getSexo());
        
        int resp = JOptionPane.showConfirmDialog(rootPane, "Confirme: \n\nNome: " + nome + 
                "\nEspecie: " + especie +
                "\nRaça: " + raca +
                "\nPeso: " + peso +
                "\nPorte: " + porte +
                "\nIdade: " + idade +
                "\nSexo: " + sexo);
        
        if(resp == 0){
            Model.Animal ani = new Model.Animal();
            ani.setId(a.getId());
            ani.setNome(nome);
            ani.setEspecie(especie);
            ani.setRaca(raca);
            ani.setPeso(peso);
            ani.setPorte(porte);
            ani.setIdade(idade);
            ani.setSexo(sexo);
            ani.setCliente(c);
            
            Controller.AnimalController ac = new Controller.AnimalController();
            ac.editar(ani);
            
            DAO.AnimalDAO dao = new DAO.AnimalDAO();

            ArrayList<Model.Animal> animais = dao.listarParaCliente(c.getId());

            DefaultTableModel dtm = (DefaultTableModel) tblAnimais.getModel();

            // Limpa todas as linhas da tabela
            dtm.setRowCount(0);

            // Percorre a lista de clientes
            for (Model.Animal animal : animais) {

                dtm.addRow(new Object[]{
                    animal.getId(),
                    animal.getNome(),
                    animal.getEspecie(),
                    animal.getRaca(),
                    animal.getPeso(),
                    animal.getPorte(),
                    animal.getIdade(),
                    animal.getSexo()
                });
            }
        }
    }//GEN-LAST:event_btnEditarAnimalActionPerformed

    private void btnExcluirAnimalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirAnimalActionPerformed
        
        selecionado();
        
        JOptionPane.showMessageDialog(rootPane, "EXCLUSÃO! Confirme os dados antes de excluir!");
        
        int resp = JOptionPane.showConfirmDialog(rootPane, "Confirme Exclusão: \n\nNome: " + a.getNome() + 
                "\nEspecie: " + a.getEspecie() +
                "\nRaça: " + a.getRaca() +
                "\nPeso: " + a.getPeso() +
                "\nPorte: " + a.getPorte() +
                "\nIdade: " + a.getIdade() +
                "\nSexo: " + a.getSexo());
        
        if(resp == 0){
            Controller.AnimalController ac = new Controller.AnimalController();
            ac.excluir(a.getId());
            
            DAO.AnimalDAO dao = new DAO.AnimalDAO();

            ArrayList<Model.Animal> animais = dao.listarParaCliente(c.getId());

            DefaultTableModel dtm = (DefaultTableModel) tblAnimais.getModel();

            // Limpa todas as linhas da tabela
            dtm.setRowCount(0);

            // Percorre a lista de clientes
            for (Model.Animal animal : animais) {

                dtm.addRow(new Object[]{
                    animal.getId(),
                    animal.getNome(),
                    animal.getEspecie(),
                    animal.getRaca(),
                    animal.getPeso(),
                    animal.getPorte(),
                    animal.getIdade(),
                    animal.getSexo()
                });
            }
        }
    }//GEN-LAST:event_btnExcluirAnimalActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdicionarAnimal;
    private javax.swing.JButton btnAgendarConsulta;
    private javax.swing.JButton btnEditarAnimal;
    private javax.swing.JButton btnExcluirAnimal;
    private javax.swing.JToggleButton btnVoltar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblNome;
    private javax.swing.JTable tblAnimais;
    // End of variables declaration//GEN-END:variables
}
