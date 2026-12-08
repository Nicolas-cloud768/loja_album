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
import model.bean.Genero;

/**
 *
 * @author gregory
 */
public class GeneroDAO {
    public ArrayList<Genero> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Genero> listaGeneros = new ArrayList();
        
        try {
            String query = "SELECT * FROM genero";
            stmt = con.prepareStatement(query);
            rs = stmt.executeQuery();
            
            while(rs.next()) {
                Genero g = new Genero();
                g.setId(rs.getInt("id_genero"));
                g.setDescricao(rs.getString("descricao"));
                
                listaGeneros.add(g);
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Gêneros. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return listaGeneros;
    }
    
    public Genero read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String query = "SELECT * FROM genero WHERE id_genero = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();
            
            if(rs.next()) {
                Genero g = new Genero();
                g.setId(rs.getInt("id_genero"));
                g.setDescricao(rs.getString("descricao"));
                
                return g;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Gênero. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
    }

    public void create(Genero g) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "INSERT INTO genero(descricao) VALUES(?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, g.getDescricao());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Gênero cadastrado com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Gênero. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public void update(Genero g) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "UPDATE genero SET descricao = ? WHERE id_genero = ?";
            stmt = con.prepareStatement(query);
            stmt.setString(1, g.getDescricao());
            stmt.setInt(2, g.getId());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Gênero atualizado com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao editar Gênero. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public void destroy(Genero g) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "DELETE FROM genero WHERE id_genero = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, g.getId());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Gênero excluído com sucesso!");
        }
        catch(SQLException ex) {
            if(ex.getErrorCode() == 1451) {
                JOptionPane.showMessageDialog(null, "Não é possível excluir: existem Albuns cadastrados com este Gênero.");
            }
            else {
                JOptionPane.showMessageDialog(null, "Falha ao excluir Gênero. Erro: " + ex.getMessage());
            }
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
