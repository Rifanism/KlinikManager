package com.my.klinikmanager.manager;

import com.my.klinikmanager.model.Dokter;
import com.my.klinikmanager.database.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DokterManager {
    public boolean insert(Dokter dokter){
        Connection conn = null;
        PreparedStatement psDokter = null;

        try{
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            String sqlDok = "INSERT INTO dokter(id, spesialis, nomor_izin) VALUES (?, ?, ?)";
            psDokter = conn.prepareStatement(sqlDok);
            psDokter.setInt(1, dokter.getId());
            psDokter.setString(2, dokter.getSpesialis());
            psDokter.setString(3, dokter.getNomorIzin());
            psDokter.executeUpdate();

            conn.commit();
            return true;

        }catch(SQLException e) {
            e.printStackTrace();
            try { if (conn != null) conn.rollback(); } catch (SQLException ignored) {}
            return false;

        } finally {
            try { if (psDokter != null) psDokter.close(); } catch (SQLException ignored) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
        }
    }
    
    public Dokter getById(int id) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBConnection.getConnection();
            String sql = "SELECT u.id, u.username, u.password, u.name, u.email, u.phone, u.role, d.spesialis, d.nomor_izin FROM users u JOIN dokter d ON u.id = d.id WHERE u.id = ?";

            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Dokter(
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("role"),
                    rs.getString("spesialis"),
                    rs.getString("nomor_izin")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();

        } finally {
            try { if (ps != null) ps.close(); } catch (SQLException ignored) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
        }
        return null;
    }
    
    public List<Dokter> getAll() {
        List<Dokter> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBConnection.getConnection();
            String sql = "SELECT u.id, u.username, u.password, u.name, u.email, u.phone, u.role, d.spesialis, d.nomor_izin FROM users u JOIN dokter d ON u.id = d.id ORDER BY u.name";

            ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                list.add(new Dokter(
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("role"),
                    rs.getString("spesialis"),
                    rs.getString("nomor_izin")
                ));
            }

        }catch(SQLException e){
            e.printStackTrace();

        }finally{
            try{ if (ps != null) ps.close();} catch(SQLException ignored){}
            try{ if (conn != null) conn.close();} catch(SQLException ignored){}
        }
        return list;
    }
}
