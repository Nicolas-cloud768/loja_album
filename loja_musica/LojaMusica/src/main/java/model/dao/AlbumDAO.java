/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Album;
import model.bean.Genero;

/**
 *
 * @author Aluno
 */
public class AlbumDAO {
    public void create(Album a) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "INSERT INTO album(artista, duracao, quantas_musicas, id_genero) VALUES(?,?,?,?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, a.getArtista());
            stmt.setInt(2, a.getDuracao());
            stmt.setInt(3, a.getQuantas_musica());
            stmt.setInt(4, a.getGenero().getId()); // Associação com a classe Genero
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Album cadastrado com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Album. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public ArrayList<Album> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Album> listaAlbuns = new ArrayList();
        
        try {
            String query = "SELECT * FROM album";
            stmt = con.prepareStatement(query);
            
            rs = stmt.executeQuery();
            
            while(rs.next()) {
                Album a = new Album();
                a.setId_album(rs.getInt("id_album"));
                a.setArtista(rs.getString("artista"));
                a.setDuracao(rs.getInt("duracao"));
                a.setQuantas_musica(rs.getInt("quantas_musicas"));
                
                // Definir o atributo da associação (fk)
                GeneroDAO daoGenero = new GeneroDAO();
                Genero g = daoGenero.read(rs.getInt("id_genero"));
                a.setGenero(g);                
                
                listaAlbuns.add(a);
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Albuns. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return listaAlbuns;
    }
    
    public Album read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;        
        
        try {
            String query = "SELECT * FROM album WHERE id_album = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            
            if(rs.next()) {
                Album a = new Album();
                a.setId_album(rs.getInt("id_album"));
                a.setArtista(rs.getString("artista"));
                a.setDuracao(rs.getInt("duracao"));
                a.setQuantas_musica(rs.getInt("quantas_musicas"));
                
                // Definir o atributo da associação (fk)
                GeneroDAO daoGenero = new GeneroDAO();
                Genero g = daoGenero.read(rs.getInt("id_genero"));
                a.setGenero(g);
                
                return a;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Album. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
    }
    
    public void update(Album a) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "UPDATE album "
                    + "SET artista = ?, duracao = ?, quantas_musicas = ?, id_genero = ? "
                    + "WHERE id_album = ?";
            stmt = con.prepareStatement(query);
            stmt.setString(1, a.getArtista());
            stmt.setInt(2, a.getDuracao());
            stmt.setInt(3, a.getQuantas_musica());
            stmt.setInt(4, a.getGenero().getId());
            stmt.setInt(5, a.getId_album());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Album atualizado com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao editar Album. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public void destroy(Album a) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "DELETE FROM album WHERE id_album = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, a.getId_album());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Album excluído com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Album. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
