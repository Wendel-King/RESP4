/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.resp2;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author gaspa
 */
public class permissao {
    public void definir (String tipo){
        EntityManagerFactory fabricaEntidade = Persistence.createEntityManagerFactory("RESP");
        EntityManager manager = fabricaEntidade.createEntityManager();
        
        String sql = "update loginn set tipo = ? where id = 1";
        try {
            Connection conexao = DriverManager.getConnection("jdbc:mysql://localhost:3306/resp", "root", "W280209f*");
            PreparedStatement statement = conexao.prepareStatement(sql);
                                  
            statement.setString(1, tipo);
            statement.executeUpdate();
            
            
        } catch (SQLException ex) {
                ex.printStackTrace();
        }
    }
    
    
    public String conferir(){
        String tipo = "";
        
        EntityManagerFactory fabricaEntidade = Persistence.createEntityManagerFactory("RESP");
        EntityManager manager = fabricaEntidade.createEntityManager();
        
        String sql = "SELECT * FROM loginn WHERE id = 1";
        Loginn usuarioEncontrado = null;
try {
            Connection conexao = DriverManager.getConnection("jdbc:mysql://localhost:3306/resp", "root", "W280209f*");
            PreparedStatement statement = conexao.prepareStatement(sql);

            ResultSet rs = statement.executeQuery();
                      
            if (rs.next()) {
                usuarioEncontrado = new Loginn();
                usuarioEncontrado.setTipo(rs.getString("tipo"));
                tipo = usuarioEncontrado.getTipo();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    return tipo;
    }
}
