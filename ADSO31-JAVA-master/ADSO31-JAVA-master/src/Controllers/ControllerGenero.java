/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controllers;
import java.sql.*;
import Configuracion.ConexionLocal;
import Models.ModelGenero;
import java.util.ArrayList;
import java.util.List;

public class ControllerGenero {
    public List<ModelGenero> ObtenerGeneros() {
        List<ModelGenero> lista = new ArrayList<>();
        String sql = "SELECT id, nombre FROM Genero ORDER BY id";

        try (Connection conn = ConexionLocal.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                ModelGenero genero = new ModelGenero();
                genero.setId(rs.getInt("id"));
                genero.setNombre(rs.getString("nombre"));
                lista.add(genero);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    
    public String obtenerNombrePorId(int id) {
        String sql = "SELECT nombre FROM Genero WHERE id = ?";
        try (Connection conn = ConexionLocal.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("nombre");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "Desconocido";
    }
}
