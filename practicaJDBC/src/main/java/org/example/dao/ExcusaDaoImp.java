package org.example.dao;

import org.example.model.Excusa;
import org.example.util.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ExcusaDaoImp implements ExcusaDao{
    @Override
    public List<Excusa> consultantBasic() {
        List<Excusa> excusas = new ArrayList<>();

        String sql = "select alumno, excusa, dias_retraso, nivel_drama from excusa_entrega order by nivel_drama desc";

        try (Connection conexion = ConexionBD.getConnection()){
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                excusas.add(new Excusa(
                        rs.getString("alumno"),
                        rs.getString("excusa"),
                        rs.getInt("dias_retraso"),
                        rs.getInt("nivel_drama")
                ));
            }
        }catch (SQLException sqle){
            sqle.printStackTrace();
        }

        return excusas;
    }

    @Override
    public List<Excusa> consultantLikeBetween() {

        String sql = "SELECT * " +
                     "FROM excusa_entrega " +
                     "WHERE (excusa LIKE '%perro%' OR excusa LIKE '%gato%') " +
                     "AND dias_retraso between 2 and 6 " +
                     "ORDER BY dias_retraso DESC";

        return listaSegunSentencia(sql);
    }

    @Override
    public List<Excusa> consultantIsNull() {

        String sql = "SELECT * " +
                     "FROM excusa_entrega " +
                     "WHERE fecha_entrega IS NULL " +
                     "AND (credibilidad <4 OR nivel_drama >=9)";

        return listaSegunSentencia(sql);
    }

    @Override
    public List<Excusa> consultantAvanzada() {

        String sql = "SELECT * " +
                "FROM excusa_entrega " +
                "WHERE (nivel_drama >=8 AND credibilidad <=3) " +
                "OR (dias_retraso BETWEEN 2 AND 5 AND excusa LIKE '%perro%') " +
                "ORDER BY dias_retraso DESC";

        return listaSegunSentencia(sql);
    }

    private List<Excusa> listaSegunSentencia(String sql){
        List<Excusa> excusas = new ArrayList<>();

        try (Connection conexion = ConexionBD.getConnection()){
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                excusas.add(new Excusa(
                        rs.getInt("id"),
                        rs.getString("alumno"),
                        rs.getString("curso"),
                        rs.getString("excusa"),
                        rs.getInt("dias_retraso"),
                        rs.getInt("credibilidad"),
                        rs.getDate("fecha_entrega"),
                        rs.getBoolean("aprobada_por_profesor"),
                        rs.getInt("nivel_drama")
                ));
            }
        }catch (SQLException sqle){
            sqle.printStackTrace();
        }

        return excusas;
    }
}
