package APS.VIEW;

import APS.DAO.ImagemDAO;
import APS.MODEL.Imagem;
import java.awt.Image;
import java.io.File;
import java.io.FileInputStream;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

public class TelaAlteracao extends javax.swing.JFrame {

    private final Imagem imagemOriginal;
    private final ImagemDAO imagemDAO;
    private final Tela telaPrincipal;
    private File novoArquivoSelecionado = null;

    public TelaAlteracao(Imagem imagem, Tela telaPrincipal) {
        initComponents();
        
        this.imagemOriginal = imagem;
        this.imagemDAO = new ImagemDAO();
        this.telaPrincipal = telaPrincipal;

        carregarDadosIniciais();
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private
    TelaAlteracao() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    private void carregarDadosIniciais() {
        txtNovoNome.setText(imagemOriginal.getNome());
        byte[] bytesDaImagem = imagemDAO.getImagemPorId(imagemOriginal.getId());
        imagemOriginal.setDadosImagem(bytesDaImagem);
        exibirPreview(bytesDaImagem);
        lblNovoCaminho.setText("Nenhum novo arquivo selecionado.");
    }

    private void exibirPreview(byte[] bytesDaImagem) {
        if (bytesDaImagem != null && bytesDaImagem.length > 0 && labelPreview.getWidth() > 0) {
            ImageIcon iconeOriginal = new ImageIcon(bytesDaImagem);
            Image imgOriginal = iconeOriginal.getImage();

            Image imgRedimensionada = imgOriginal.getScaledInstance(
                labelPreview.getWidth(), 
                labelPreview.getHeight(), 
                Image.SCALE_SMOOTH
            );

            labelPreview.setIcon(new ImageIcon(imgRedimensionada));
            labelPreview.setText("");
        } else {
            labelPreview.setIcon(null);
            labelPreview.setText("Sem Preview");
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtNovoNome = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        labelPreview = new javax.swing.JLabel();
        btnSelecionarNovaImagem = new javax.swing.JButton();
        lblNovoCaminho = new javax.swing.JLabel();
        btnSalvar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(187, 187, 187));

        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Alterar nome da imagem");

        txtNovoNome.setBackground(new java.awt.Color(255, 255, 255));
        txtNovoNome.setForeground(new java.awt.Color(0, 0, 0));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        labelPreview.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(labelPreview, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(labelPreview, javax.swing.GroupLayout.DEFAULT_SIZE, 176, Short.MAX_VALUE)
        );

        btnSelecionarNovaImagem.setBackground(new java.awt.Color(255, 255, 255));
        btnSelecionarNovaImagem.setForeground(new java.awt.Color(0, 0, 0));
        btnSelecionarNovaImagem.setText("Selecionar Nova Imagem");
        btnSelecionarNovaImagem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSelecionarNovaImagemActionPerformed(evt);
            }
        });

        lblNovoCaminho.setForeground(new java.awt.Color(0, 0, 0));

        btnSalvar.setBackground(new java.awt.Color(255, 255, 255));
        btnSalvar.setForeground(new java.awt.Color(0, 0, 0));
        btnSalvar.setText("Salvar");
        btnSalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalvarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnSelecionarNovaImagem)
                        .addGap(18, 18, 18)
                        .addComponent(btnSalvar))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(jLabel1)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtNovoNome, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(lblNovoCaminho))
                .addContainerGap(51, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtNovoNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSelecionarNovaImagem)
                    .addComponent(btnSalvar))
                .addGap(39, 39, 39)
                .addComponent(lblNovoCaminho, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(40, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSelecionarNovaImagemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSelecionarNovaImagemActionPerformed
        JFileChooser seletor = new JFileChooser();
        seletor.setDialogTitle("Selecione a NOVA imagem");
        seletor.setFileFilter(new FileNameExtensionFilter("Arquivos de Imagem", "jpg", "png", "gif", "bmp"));

        int resultado = seletor.showOpenDialog(this);
        if (resultado == JFileChooser.APPROVE_OPTION) {
            this.novoArquivoSelecionado = seletor.getSelectedFile();
            lblNovoCaminho.setText(novoArquivoSelecionado.getName());

            try (FileInputStream fis = new FileInputStream(novoArquivoSelecionado)) {
                exibirPreview(fis.readAllBytes());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_btnSelecionarNovaImagemActionPerformed

    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarActionPerformed
        String novoNome = txtNovoNome.getText().trim();

        if (novoNome.isEmpty()) {
            JOptionPane.showMessageDialog(this, "O nome não pode ser vazio.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!novoNome.equalsIgnoreCase(imagemOriginal.getNome()) && imagemDAO.nomeJaExiste(novoNome)) {
            JOptionPane.showMessageDialog(this, "Já existe uma imagem com este nome. Por favor, escolha outro.", "Nome Duplicado", JOptionPane.ERROR_MESSAGE);
            return; 
        }


        if (novoArquivoSelecionado != null) {
            try (FileInputStream fis = new FileInputStream(novoArquivoSelecionado)) {
                long novoTamanho = novoArquivoSelecionado.length();
                boolean sucesso = imagemDAO.alterar(imagemOriginal.getId(), novoNome.trim(), novoTamanho, fis);
                if (sucesso) {                    
                    telaPrincipal.refreshAndSelectImage(imagemOriginal.getId());
                    this.dispose(); 
                } else {
                    JOptionPane.showMessageDialog(this, "Falha ao alterar a imagem no banco de dados.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Erro ao ler o novo arquivo de imagem.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        } else {

            boolean sucesso = imagemDAO.alterarApenasNome(imagemOriginal.getId(), novoNome.trim());
            if(sucesso) {                
                telaPrincipal.refreshAndSelectImage(imagemOriginal.getId());
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Falha ao alterar o nome da imagem.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnSalvarActionPerformed

   
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TelaAlteracao().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSalvar;
    private javax.swing.JButton btnSelecionarNovaImagem;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel labelPreview;
    private javax.swing.JLabel lblNovoCaminho;
    private javax.swing.JTextField txtNovoNome;
    // End of variables declaration//GEN-END:variables
}
