/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controllers;

import Configuracion.ConexionLocal;
import Models.ModelVideojuego;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ControllerVideojuego {

    public boolean insertar(ModelVideojuego v) {
        String sql = "INSERT INTO Videojuego (titulo, desarrollador, editor, fecha_lanzamiento, plataforma, genero_id) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionLocal.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, v.getTitulo());  
            stmt.setString(2, v.getDesarrollador());
            stmt.setString(3, v.getEditor());  
            stmt.setDate(4, new java.sql.Date(v.getFechaLanzamiento().getTime()));
            stmt.setString(5, v.getPlataforma()); 
            stmt.setInt(6, v.getGenero_id()); 

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public List<ModelVideojuego> listar() {
        List<ModelVideojuego> lista = new ArrayList<>();
        String sql = "SELECT * FROM Videojuego";
        try (Connection conn = ConexionLocal.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                ModelVideojuego v = new ModelVideojuego();
                v.setId(rs.getInt("id"));
                v.setTitulo(rs.getString("titulo"));
                v.setDesarrollador(rs.getString("desarrollador")); 
                v.setEditor(rs.getString("editor"));  
                v.setFechaLanzamiento(rs.getDate("fecha_lanzamiento"));
                v.setPlataforma(rs.getString("plataforma"));
                v.setGenero_id(rs.getInt("genero_id")); 
                lista.add(v);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    
    public boolean actualizar(ModelVideojuego v) {
        String sql = "UPDATE Videojuego SET titulo = ?, desarrollador = ?, editor = ?, fecha_lanzamiento = ?, plataforma = ?, genero_id = ? WHERE id = ?";
        try (Connection conn = ConexionLocal.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, v.getTitulo());
            stmt.setString(2, v.getDesarrollador());
            stmt.setString(3, v.getEditor());
            stmt.setDate(4, new java.sql.Date(v.getFechaLanzamiento().getTime()));
            stmt.setString(5, v.getPlataforma());
            stmt.setInt(6, v.getGenero_id());
            stmt.setInt(7, v.getId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM Videojuego WHERE id = ?";
        try (Connection conn = ConexionLocal.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public ModelVideojuego buscarPorTitulo(String titulo) {
    String sql = "SELECT * FROM Videojuego WHERE titulo LIKE ? LIMIT 1";
    try (Connection conn = ConexionLocal.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, "%" + titulo + "%");
        try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    ModelVideojuego v = new ModelVideojuego();
                    // Se usan los setters de ModelVideojuego con las nuevas columnas.
                    v.setId(rs.getInt("id"));
                    v.setTitulo(rs.getString("titulo"));
                    v.setDesarrollador(rs.getString("desarrollador"));
                    v.setEditor(rs.getString("editor"));
                    v.setFechaLanzamiento(rs.getDate("fecha_lanzamiento"));
                    v.setPlataforma(rs.getString("plataforma"));
                    v.setGenero_id(rs.getInt("genero_id"));
                    return v;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // No encontrado
    }
}