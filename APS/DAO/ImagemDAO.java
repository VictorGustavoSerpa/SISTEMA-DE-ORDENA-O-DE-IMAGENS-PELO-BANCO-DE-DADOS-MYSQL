package APS.DAO;

import APS.MODEL.Imagem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.io.InputStream;
import java.util.concurrent.ThreadLocalRandom;

public class ImagemDAO {

    private static final long MIN_12_DIGITOS = 1000000000000000L;
    private static final long MAX_12_DIGITOS = 9999999999999999L;

    // --- MÉTODO PARA LISTAR ---
    public List<Imagem> listarTodas() {
        
        String sql = "SELECT id, codigo_imagem, nome_imagem, tamanho_imagem FROM imagens ORDER BY RAND()";
        List<Imagem> listaDeImagens = new ArrayList<>();

        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Imagem img = new Imagem();
                img.setId(rs.getLong("id")); 
                img.setCodigoImagem(rs.getLong("codigo_imagem")); 
                img.setNome(rs.getString("nome_imagem"));
                img.setTamanho(rs.getLong("tamanho_imagem"));
                listaDeImagens.add(img);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listaDeImagens;
    }

    // --- MÉTODO ADICIONAR ---
    public boolean adicionar(Imagem imagem, InputStream streamDaImagem) {
        String sql = "INSERT INTO imagens (codigo_imagem, nome_imagem, tamanho_imagem, imagem) VALUES (?, ?, ?, ?)";
        long idRandomizado = ThreadLocalRandom.current().nextLong(MIN_12_DIGITOS, MAX_12_DIGITOS + 1);
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, idRandomizado); 
            imagem.setCodigoImagem(idRandomizado);
            stmt.setString(2, imagem.getNome());
            stmt.setLong(3, imagem.getTamanho());
            stmt.setBinaryStream(4, streamDaImagem, imagem.getTamanho());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    // --- MÉTODO EXCLUIR ---
    public boolean excluir(long id) {
        String sql = "DELETE FROM imagens WHERE id = ?"; 
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // --- MÉTODO ALTERAR ---
    public boolean alterar(long id, String novoNome, long novoTamanho, InputStream novaImagemStream) {
        String sql = "UPDATE imagens SET nome_imagem = ?, tamanho_imagem = ?, imagem = ? WHERE id = ?";
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, novoNome);
            stmt.setLong(2, novoTamanho);
            stmt.setBinaryStream(3, novaImagemStream, novoTamanho);
            stmt.setLong(4, id);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean alterarApenasNome(long id, String novoNome) {
        String sql = "UPDATE imagens SET nome_imagem = ? WHERE id = ?";
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, novoNome);
            stmt.setLong(2, id);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public byte[] getImagemPorId(long id) {
        String sql = "SELECT imagem FROM imagens WHERE id = ?";
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBytes("imagem");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public boolean nomeJaExiste(String nome) {
        String sql = "SELECT id FROM imagens WHERE nome_imagem = ?";
        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return true;
        }
    }
    

    public Imagem buscarPorNome(String nome) {
        String sql = "SELECT id, codigo_imagem, nome_imagem, tamanho_imagem FROM imagens WHERE nome_imagem = ?";

        // Declara o objeto que será retornado (começa como nulo)
        Imagem imagemEncontrada = null; 

        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Define o parâmetro da busca (o '?' na query)
            stmt.setString(1, nome);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    // Se encontrou, cria o objeto e preenche com os dados do banco
                    imagemEncontrada = new Imagem();
                    imagemEncontrada.setId(rs.getLong("id"));
                    imagemEncontrada.setCodigoImagem(rs.getLong("codigo_imagem"));
                    imagemEncontrada.setNome(rs.getString("nome_imagem"));
                    imagemEncontrada.setTamanho(rs.getLong("tamanho_imagem"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Retorna o objeto (será 'null' se não encontrou nada, ou o objeto preenchido se encontrou)
        return imagemEncontrada;
    }
}