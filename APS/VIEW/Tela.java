package APS.VIEW;

import APS.UTIL.MetodoDeOrdenacao;
import APS.UTIL.Cronometro;
import APS.DAO.ImagemDAO;
import APS.MODEL.Imagem;
import java.awt.Cursor;
import java.awt.Image;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel; 
import javax.swing.SwingUtilities;

public class Tela extends javax.swing.JFrame {

    private ImagemDAO imagemDAO;
    private List<Imagem> listaDeImagens;
    private DefaultTableModel tableModel;
    private Cronometro cronometro;

    public Tela() {
        initComponents();
        
        tabelaImagens.setAutoCreateRowSorter(false);
        tabelaImagens.getTableHeader().setReorderingAllowed(false);
        
        tabelaImagens.getColumnModel().getColumn(0).setPreferredWidth(50);
        tabelaImagens.getColumnModel().getColumn(1).setPreferredWidth(120);
        tabelaImagens.getColumnModel().getColumn(2).setPreferredWidth(100);
        
        // Cria um renderizador que alinha o texto da tabela ao centro
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        // Aplica este renderizador em todas as colunas
        tabelaImagens.getColumnModel().getColumn(0).setCellRenderer(centerRenderer); // Coluna ID
        tabelaImagens.getColumnModel().getColumn(1).setCellRenderer(centerRenderer); // Coluna código
        tabelaImagens.getColumnModel().getColumn(2).setCellRenderer(centerRenderer); // Coluna Nome
        tabelaImagens.getColumnModel().getColumn(3).setCellRenderer(centerRenderer); // Coluna Tamanho

        
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        
        
        this.imagemDAO = new ImagemDAO();
        this.listaDeImagens = new ArrayList<>();
        this.tableModel = (DefaultTableModel) tabelaImagens.getModel();

        adicionarListenerNaTabela();
        
        Combo_Box_Ordenacao.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Bubble-sort", "Merge-sort", "Quick-sort" }));

        carregarDadosDoBanco();
    }

    private void carregarDadosDoBanco() {
        try {
            List<Imagem> imagensDoBanco = imagemDAO.listarTodas();

            listaDeImagens.clear();
            if (imagensDoBanco != null) {
                listaDeImagens.addAll(imagensDoBanco);
            }

            if (listaDeImagens.isEmpty()) {
                JOptionPane.showMessageDialog(Tela.this, "Nenhuma imagem encontrada no banco de dados.", "Aviso", JOptionPane.WARNING_MESSAGE);
            } 

            atualizarTabelaVisual();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(Tela.this, "Erro ao carregar dados do banco: " + e.getMessage(), "Erro Crítico", JOptionPane.ERROR_MESSAGE);
        } 
    }
    


    private void atualizarTabelaVisual() {
        tableModel.setRowCount(0); 
        if (this.listaDeImagens != null) {
            for (Imagem img : this.listaDeImagens) {
                long tamanhoEmBytes = img.getTamanho();
                Object[] rowData = {img.getId(), img.getCodigoImagem(), img.getNome(), tamanhoEmBytes};
                tableModel.addRow(rowData);
            }
        }
    }

    private void adicionarListenerNaTabela() {
        tabelaImagens.getSelectionModel().addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            @Override
            public void valueChanged(javax.swing.event.ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    exibirImagemSelecionada();
                }
            }
        });
    }
    
    private Imagem getImagemSelecionadaNaTabela() {
        int selectedRow = tabelaImagens.getSelectedRow();
        // Verifica se alguma linha foi realmente selecionada
        if (selectedRow != -1) {
            // Pega o ID que está na primeira coluna 
            long idDaTabela = (long) tableModel.getValueAt(selectedRow, 0);

            // Percorre cada objeto dentro da Lista
            for (Imagem img : listaDeImagens) {
                // Compara o ID da imagem atual do loop com o ID da tabela
                if (img.getId() == idDaTabela) {
                    // Se encontrou a imagem correspondente, retorna a imagem
                    return img;
                }
            }
        }

        return null;
    }


    private void exibirImagemSelecionada() {
        Imagem imagemSelecionada = getImagemSelecionadaNaTabela();
        
        if (imagemSelecionada != null) {
            byte[] bytesDaImagem = imagemDAO.getImagemPorId(imagemSelecionada.getId());
            if (bytesDaImagem != null && bytesDaImagem.length > 0 && labelPreview.getWidth() > 0) {
                ImageIcon icone = new ImageIcon(bytesDaImagem);
                Image imagemRedimensionada = icone.getImage().getScaledInstance(labelPreview.getWidth(), labelPreview.getHeight(), Image.SCALE_SMOOTH);
                labelPreview.setIcon(new ImageIcon(imagemRedimensionada));
                labelPreview.setText("");
            }
        }
    }

    
    public void refreshAndSelectImage(long imageIdToSelect) {
    //Recarrega os dados do banco
    carregarDadosDoBanco();

    // Procura pela linha correspondente ao ID da imagem atualizada
    for (int i = 0; i < tableModel.getRowCount(); i++) {
        // Pega o valor do ID da primeira coluna
        long idNaLinha = (long) tableModel.getValueAt(i, 0); 

        if (idNaLinha == imageIdToSelect) {
            //Seleciona a linha encontrada na tabela
            tabelaImagens.setRowSelectionInterval(i, i);

            // Garante que a linha selecionada esteja visível na tela
            tabelaImagens.scrollRectToVisible(tabelaImagens.getCellRect(i, 0, true));

            //  Para o loop
            break; 
        }
    }
}
    
    public void atualizarRelogio(String tempo) {
    relogio_ordenacao.setText(tempo);
    }
    
        
    private void travarComponentes() {
        Botao_Ordenacao.setEnabled(false);
        Botao_Adicionar.setEnabled(false);
        Botao_Aterar.setEnabled(false);
        Botao_Excluir.setEnabled(false);
        Botao_Pesquisa.setEnabled(false);
        Caixa_Texto_Pesquisa.setEnabled(false);
        Combo_Box_Ordenacao.setEnabled(false);
        radioCodigo.setEnabled(false);
        radioTamanho.setEnabled(false);
        tabelaImagens.setEnabled(false);

        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
    }


    private void destravarComponentes() {
        Botao_Ordenacao.setEnabled(true);
        Botao_Adicionar.setEnabled(true);
        Botao_Aterar.setEnabled(true);
        Botao_Excluir.setEnabled(true);
        Botao_Pesquisa.setEnabled(true);
        Caixa_Texto_Pesquisa.setEnabled(true);
        Combo_Box_Ordenacao.setEnabled(true);
        radioCodigo.setEnabled(true);
        radioTamanho.setEnabled(true);
        tabelaImagens.setEnabled(true);

        this.setCursor(Cursor.getDefaultCursor());
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        Fundo_Tela = new javax.swing.JPanel();
        Titulo = new javax.swing.JLabel();
        Titulo_Ordenacao = new javax.swing.JLabel();
        Combo_Box_Ordenacao = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        Caixa_Texto_Pesquisa = new javax.swing.JTextPane();
        Botao_Pesquisa = new javax.swing.JButton();
        ImagePanel = new javax.swing.JPanel();
        labelPreview = new javax.swing.JLabel();
        Botao_Ordenacao = new javax.swing.JButton();
        Tempo_Ordenacao = new javax.swing.JLabel();
        relogio_ordenacao = new javax.swing.JLabel();
        Botao_Aterar = new javax.swing.JButton();
        Botao_Excluir = new javax.swing.JButton();
        Botao_Adicionar = new javax.swing.JButton();
        jSeparator3 = new javax.swing.JSeparator();
        radioCodigo = new javax.swing.JRadioButton();
        radioTamanho = new javax.swing.JRadioButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabelaImagens = new javax.swing.JTable();
        jSeparator4 = new javax.swing.JSeparator();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Fundo_Tela.setBackground(new java.awt.Color(204, 204, 204));

        Titulo.setBackground(new java.awt.Color(255, 255, 255));
        Titulo.setFont(new java.awt.Font("Georgia", 1, 24)); // NOI18N
        Titulo.setForeground(new java.awt.Color(0, 0, 0));
        Titulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Titulo.setText("SISTEMA DE ORDENAÇÃO DE IMAGENS");

        Titulo_Ordenacao.setForeground(new java.awt.Color(0, 0, 0));
        Titulo_Ordenacao.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Titulo_Ordenacao.setText("ESCOLHA O METODO DE ORDENAÇÃO:");
        Titulo_Ordenacao.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        Combo_Box_Ordenacao.setBackground(new java.awt.Color(255, 255, 255));
        Combo_Box_Ordenacao.setForeground(new java.awt.Color(0, 0, 0));
        Combo_Box_Ordenacao.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Buble-sort", "Merge-sort", "Quick-sort" }));
        Combo_Box_Ordenacao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Combo_Box_OrdenacaoActionPerformed(evt);
            }
        });

        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("PESQUISE A IMAGEM PELO NOME:");

        Caixa_Texto_Pesquisa.setBackground(new java.awt.Color(255, 255, 255));
        Caixa_Texto_Pesquisa.setForeground(new java.awt.Color(0, 0, 0));
        Caixa_Texto_Pesquisa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Caixa_Texto_PesquisaKeyPressed(evt);
            }
        });
        jScrollPane1.setViewportView(Caixa_Texto_Pesquisa);

        Botao_Pesquisa.setBackground(new java.awt.Color(255, 255, 255));
        Botao_Pesquisa.setForeground(new java.awt.Color(0, 0, 0));
        Botao_Pesquisa.setText("🔍");
        Botao_Pesquisa.setBorder(null);
        Botao_Pesquisa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Botao_PesquisaActionPerformed(evt);
            }
        });

        ImagePanel.setBackground(new java.awt.Color(255, 255, 255));
        ImagePanel.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, null, new java.awt.Color(0, 0, 0), null, null));

        labelPreview.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        labelPreview.setForeground(new java.awt.Color(0, 0, 0));
        labelPreview.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout ImagePanelLayout = new javax.swing.GroupLayout(ImagePanel);
        ImagePanel.setLayout(ImagePanelLayout);
        ImagePanelLayout.setHorizontalGroup(
            ImagePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(labelPreview, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        ImagePanelLayout.setVerticalGroup(
            ImagePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(labelPreview, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
        );

        Botao_Ordenacao.setBackground(new java.awt.Color(255, 255, 255));
        Botao_Ordenacao.setForeground(new java.awt.Color(0, 0, 0));
        Botao_Ordenacao.setText("🔍");
        Botao_Ordenacao.setBorder(null);
        Botao_Ordenacao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Botao_OrdenacaoActionPerformed(evt);
            }
        });

        Tempo_Ordenacao.setForeground(new java.awt.Color(0, 0, 0));
        Tempo_Ordenacao.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Tempo_Ordenacao.setText("TEMPO DE ORDENAÇÃO:");
        Tempo_Ordenacao.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        relogio_ordenacao.setForeground(new java.awt.Color(0, 0, 0));
        relogio_ordenacao.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        relogio_ordenacao.setText("00:00.000 Ms");
        relogio_ordenacao.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        Botao_Aterar.setBackground(new java.awt.Color(255, 255, 255));
        Botao_Aterar.setForeground(new java.awt.Color(0, 0, 0));
        Botao_Aterar.setText("ALTERARAR");
        Botao_Aterar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Botao_AterarActionPerformed(evt);
            }
        });

        Botao_Excluir.setBackground(new java.awt.Color(255, 255, 255));
        Botao_Excluir.setForeground(new java.awt.Color(0, 0, 0));
        Botao_Excluir.setText("EXCLUIR");
        Botao_Excluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Botao_ExcluirActionPerformed(evt);
            }
        });

        Botao_Adicionar.setBackground(new java.awt.Color(255, 255, 255));
        Botao_Adicionar.setForeground(new java.awt.Color(0, 0, 0));
        Botao_Adicionar.setText("ADICIONAR");
        Botao_Adicionar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Botao_AdicionarActionPerformed(evt);
            }
        });

        jSeparator3.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator3.setForeground(new java.awt.Color(0, 0, 0));

        radioCodigo.setBackground(new java.awt.Color(204, 204, 204));
        buttonGroup1.add(radioCodigo);
        radioCodigo.setForeground(new java.awt.Color(0, 0, 0));
        radioCodigo.setSelected(true);
        radioCodigo.setText("Ordenar por codigo da Imagem");
        radioCodigo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioCodigoActionPerformed(evt);
            }
        });

        radioTamanho.setBackground(new java.awt.Color(204, 204, 204));
        buttonGroup1.add(radioTamanho);
        radioTamanho.setForeground(new java.awt.Color(0, 0, 0));
        radioTamanho.setText("Ordenar por Tamanho");
        radioTamanho.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radioTamanhoActionPerformed(evt);
            }
        });

        tabelaImagens.setBackground(new java.awt.Color(255, 255, 255));
        tabelaImagens.setForeground(new java.awt.Color(0, 0, 0));
        tabelaImagens.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Codigo Imagem", "Nome", "Tamanho"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Long.class, java.lang.Long.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tabelaImagens.setToolTipText("");
        tabelaImagens.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_NEXT_COLUMN);
        tabelaImagens.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        tabelaImagens.setSelectionBackground(new java.awt.Color(0, 0, 0));
        tabelaImagens.setSelectionForeground(new java.awt.Color(255, 255, 255));
        jScrollPane2.setViewportView(tabelaImagens);

        jSeparator4.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator4.setForeground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout Fundo_TelaLayout = new javax.swing.GroupLayout(Fundo_Tela);
        Fundo_Tela.setLayout(Fundo_TelaLayout);
        Fundo_TelaLayout.setHorizontalGroup(
            Fundo_TelaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator3, javax.swing.GroupLayout.Alignment.TRAILING)
            .addComponent(Titulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Fundo_TelaLayout.createSequentialGroup()
                .addGroup(Fundo_TelaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Fundo_TelaLayout.createSequentialGroup()
                        .addGap(69, 69, 69)
                        .addComponent(Tempo_Ordenacao)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(relogio_ordenacao))
                    .addGroup(Fundo_TelaLayout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(Fundo_TelaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(Fundo_TelaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(Fundo_TelaLayout.createSequentialGroup()
                                    .addComponent(Combo_Box_Ordenacao, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(Botao_Ordenacao, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(Titulo_Ordenacao, javax.swing.GroupLayout.PREFERRED_SIZE, 262, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(Fundo_TelaLayout.createSequentialGroup()
                                .addComponent(radioCodigo)
                                .addGap(18, 18, 18)
                                .addComponent(radioTamanho))))
                    .addGroup(Fundo_TelaLayout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 417, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(Fundo_TelaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Fundo_TelaLayout.createSequentialGroup()
                        .addGroup(Fundo_TelaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Fundo_TelaLayout.createSequentialGroup()
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Botao_Pesquisa, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(ImagePanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(22, 22, 22))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Fundo_TelaLayout.createSequentialGroup()
                        .addComponent(Botao_Aterar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Botao_Excluir)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Botao_Adicionar)
                        .addGap(25, 25, 25))))
            .addComponent(jSeparator4)
        );
        Fundo_TelaLayout.setVerticalGroup(
            Fundo_TelaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Fundo_TelaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Titulo, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(1, 1, 1)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(Fundo_TelaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Fundo_TelaLayout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addComponent(jLabel1)
                        .addGap(4, 4, 4)
                        .addGroup(Fundo_TelaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Botao_Pesquisa, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(Fundo_TelaLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Titulo_Ordenacao)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(Fundo_TelaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(Combo_Box_Ordenacao)
                            .addComponent(Botao_Ordenacao, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(Fundo_TelaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(radioCodigo)
                            .addComponent(radioTamanho))
                        .addGap(0, 1, Short.MAX_VALUE)))
                .addGroup(Fundo_TelaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ImagePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addGap(86, 86, 86)
                .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(43, 43, 43)
                .addGroup(Fundo_TelaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Tempo_Ordenacao)
                    .addComponent(relogio_ordenacao)
                    .addComponent(Botao_Aterar)
                    .addComponent(Botao_Excluir)
                    .addComponent(Botao_Adicionar))
                .addGap(33, 33, 33))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Fundo_Tela, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Fundo_Tela, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Combo_Box_OrdenacaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Combo_Box_OrdenacaoActionPerformed
        carregarDadosDoBanco();
        
        relogio_ordenacao.setText("00:00.000 Ms");
    }//GEN-LAST:event_Combo_Box_OrdenacaoActionPerformed

    private void Botao_PesquisaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Botao_PesquisaActionPerformed
        String nomeBusca = Caixa_Texto_Pesquisa.getText();
        if (nomeBusca == null || nomeBusca.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite um nome para pesquisar.");
            return;
        }

        // Lógica de busca alterada para usar busca linear
       Imagem imagemEncontrada = imagemDAO.buscarPorNome(nomeBusca.trim());

        if (imagemEncontrada != null) {
            JOptionPane.showMessageDialog(this, "Imagem '" + imagemEncontrada.getNome() + "' encontrada!");            
            refreshAndSelectImage(imagemEncontrada.getId());
            exibirImagemSelecionada();            
        } else {
            // Se não encontrou, avisa o usuário e limpa o preview
            JOptionPane.showMessageDialog(this, "Imagem não encontrada no banco de dados.");
            labelPreview.setIcon(null);
            labelPreview.setText("");
        }
    }//GEN-LAST:event_Botao_PesquisaActionPerformed

    private void Botao_OrdenacaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Botao_OrdenacaoActionPerformed
        if (this.listaDeImagens == null || this.listaDeImagens.isEmpty()) {
            return;
        }

        //Trava a interface
        travarComponentes();

        // Pega os dados que a thread vai precisar
        final Imagem[] arrayDeImagens = listaDeImagens.toArray(new Imagem[0]);
        final String metodoSelecionado = (String) Combo_Box_Ordenacao.getSelectedItem();
        final boolean ordenarPorCodigo = radioCodigo.isSelected();

        cronometro = new Cronometro(this);
        cronometro.resetar();

        //Cria e configura a nova thread
        Thread threadDeOrdenacao = new Thread(new Runnable() {
            @Override
            public void run() {
                //RODA EM SEGUNDO PLANO 
                try {
                    cronometro.iniciar();

                    if (ordenarPorCodigo) {
                        switch (metodoSelecionado) {
                            case "Bubble-sort":
                                MetodoDeOrdenacao.bubbleSortCodigos(arrayDeImagens);
                                break;
                            case "Merge-sort":
                                MetodoDeOrdenacao.mergeSortCodigos(arrayDeImagens, arrayDeImagens.length);
                                break;
                            case "Quick-sort":
                                MetodoDeOrdenacao.quickSortCodigos(arrayDeImagens, 0, arrayDeImagens.length - 1);
                                break;
                        }
                    } else {
                        switch (metodoSelecionado) {
                            case "Bubble-sort":
                                MetodoDeOrdenacao.bubbleSortTamanhos(arrayDeImagens);
                                break;
                            case "Merge-sort":
                                MetodoDeOrdenacao.mergeSortTamanhos(arrayDeImagens, arrayDeImagens.length);
                                break;
                            case "Quick-sort":
                                MetodoDeOrdenacao.quickSortTamanhos(arrayDeImagens, 0, arrayDeImagens.length - 1);
                                break;
                        }
                    }
                    
                    cronometro.parar();

                    // Atualiza a lista de dados
                    listaDeImagens = new ArrayList<>(Arrays.asList(arrayDeImagens));
                    
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
                    SwingUtilities.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                            atualizarTabelaVisual(); // Atualiza a tabela
                            destravarComponentes();  // Reabilita os botões e o cursor
                        }
                    });
                }
            }
        });

        // Inicia a thread
        threadDeOrdenacao.start();
    
    }//GEN-LAST:event_Botao_OrdenacaoActionPerformed

    private void Botao_AterarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Botao_AterarActionPerformed
        Imagem imagemParaAlterar = getImagemSelecionadaNaTabela();
        if (imagemParaAlterar == null) {
            JOptionPane.showMessageDialog(this, "Selecione uma imagem na tabela para alterar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        
        TelaAlteracao telaDeAlteracao = new TelaAlteracao(imagemParaAlterar, this);
        telaDeAlteracao.setVisible(true);   
    }//GEN-LAST:event_Botao_AterarActionPerformed
      
    private void Botao_ExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Botao_ExcluirActionPerformed
        Imagem imagemParaExcluir = getImagemSelecionadaNaTabela();
        if (imagemParaExcluir == null) {
            JOptionPane.showMessageDialog(this, "Selecione uma imagem na tabela para excluir.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirmacao = JOptionPane.showConfirmDialog(this, 
            "Tem certeza que deseja excluir a imagem '" + imagemParaExcluir.getNome() + "'?", 
            "Confirmar Exclusão", 
            JOptionPane.YES_NO_OPTION);

        if (confirmacao == JOptionPane.YES_OPTION) {
            boolean sucesso = imagemDAO.excluir(imagemParaExcluir.getId());
            if (sucesso) {
                JOptionPane.showMessageDialog(this, "Imagem excluída com sucesso!");
                carregarDadosDoBanco(); 
                labelPreview.setIcon(null);
            } else {
                JOptionPane.showMessageDialog(this, "Falha ao excluir a imagem do banco de dados.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_Botao_ExcluirActionPerformed

    private void Caixa_Texto_PesquisaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Caixa_Texto_PesquisaKeyPressed
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            evt.consume();
            Botao_PesquisaActionPerformed(null);
        }
    }//GEN-LAST:event_Caixa_Texto_PesquisaKeyPressed

    private void Botao_AdicionarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Botao_AdicionarActionPerformed
        JFileChooser seletor = new JFileChooser();
        seletor.setDialogTitle("Selecione uma imagem para adicionar");
        seletor.setFileFilter(new FileNameExtensionFilter("Arquivos de Imagem", "jpg", "png", "gif", "bmp"));

        int resultado = seletor.showOpenDialog(this);

        if (resultado == JFileChooser.APPROVE_OPTION) {
            File arquivoSelecionado = seletor.getSelectedFile();

            //Verifica se uma imagem com este nome já existe
            boolean nomeJaExiste = false;
            String nomeDoNovoArquivo = arquivoSelecionado.getName();

            for (Imagem img : listaDeImagens) {
                if (img.getNome().equalsIgnoreCase(nomeDoNovoArquivo)) {
                    nomeJaExiste = true;
                    break; // Se encontrou um nome igual
                }
            }

            //Verifica o nome da imagem
            if (nomeJaExiste) {
                JOptionPane.showMessageDialog(this, "Uma imagem com o nome '" + nomeDoNovoArquivo + "' já existe.", "Erro de Duplicidade", JOptionPane.ERROR_MESSAGE);
                return; 
            }

            //Se o nome não existe prosseguimos para adicionar a imagem
            try (FileInputStream fis = new FileInputStream(arquivoSelecionado)) {
                Imagem novaImagem = new Imagem();
                novaImagem.setNome(nomeDoNovoArquivo);
                novaImagem.setTamanho(arquivoSelecionado.length());

                boolean sucesso = imagemDAO.adicionar(novaImagem, fis);

                if (sucesso) {
                    JOptionPane.showMessageDialog(this, "Imagem adicionada com sucesso!");

                    // Pega o ID da imagem recém-inserida (buscando pelo nome dela)
                    Imagem imagemInserida = imagemDAO.buscarPorNome(nomeDoNovoArquivo);
                    if (imagemInserida != null) {
                        // Usa seu método que recarrega e já seleciona automaticamente
                        refreshAndSelectImage(imagemInserida.getId());
                    } else {
                        // Caso não encontre, apenas recarrega
                        carregarDadosDoBanco();
                    }
                }   else {
                    JOptionPane.showMessageDialog(this, "Falha ao adicionar a imagem no banco de dados.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Erro ao ler o arquivo da imagem: " + e.getMessage(), "Erro de Arquivo", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_Botao_AdicionarActionPerformed

    private void radioTamanhoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioTamanhoActionPerformed
        carregarDadosDoBanco();
        
        relogio_ordenacao.setText("00:00.000 Ms");
    }//GEN-LAST:event_radioTamanhoActionPerformed

    private void radioCodigoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radioCodigoActionPerformed
        carregarDadosDoBanco();
        
        relogio_ordenacao.setText("00:00.000 Ms");
    }//GEN-LAST:event_radioCodigoActionPerformed

    public static
            void main(String args[]) {
        new Tela().setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Botao_Adicionar;
    private javax.swing.JButton Botao_Aterar;
    private javax.swing.JButton Botao_Excluir;
    private javax.swing.JButton Botao_Ordenacao;
    private javax.swing.JButton Botao_Pesquisa;
    private javax.swing.JTextPane Caixa_Texto_Pesquisa;
    private javax.swing.JComboBox<String> Combo_Box_Ordenacao;
    private javax.swing.JPanel Fundo_Tela;
    private javax.swing.JPanel ImagePanel;
    private javax.swing.JLabel Tempo_Ordenacao;
    private javax.swing.JLabel Titulo;
    private javax.swing.JLabel Titulo_Ordenacao;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JLabel labelPreview;
    private javax.swing.JRadioButton radioCodigo;
    private javax.swing.JRadioButton radioTamanho;
    private javax.swing.JLabel relogio_ordenacao;
    private javax.swing.JTable tabelaImagens;
    // End of variables declaration//GEN-END:variables
}