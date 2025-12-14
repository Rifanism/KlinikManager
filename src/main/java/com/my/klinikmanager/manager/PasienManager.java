package com.my.klinikmanager.manager;

import com.my.klinikmanager.model.Pasien;
import com.my.klinikmanager.database.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PasienManager {
    public boolean insert(Pasien pasien){
        String sqlPasien = "INSERT INTO pasien (id, tanggal_lahir, alamat, gender) "
                         + "VALUES (?, ?, ?, ?)";

        Connection conn = null;
        PreparedStatement psPasien = null;

        try{
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            psPasien = conn.prepareStatement(sqlPasien);
            psPasien.setInt(1, pasien.getId());
            psPasien.setObject(2, pasien.getTanggalLahir());
            psPasien.setString(3, pasien.getAlamat());
            psPasien.setString(4, pasien.getGender());

            psPasien.executeUpdate();

            conn.commit();
            return true;

        }catch(SQLException e){
            e.printStackTrace();
            try{if(conn != null) conn.rollback();}catch(SQLException ex){}
        }finally{
            try{
                if(psPasien != null) psPasien.close();
                if(conn != null) conn.setAutoCommit(true);
            }catch(SQLException e){}
        }
        return false;
    }
    
    public boolean update(Pasien pasien){
        String sqlPasien = "INSERT INTO pasien (id, tanggal_lahir, alamat, gender) VALUES (?, ?, ?, ?) "
                         + "ON DUPLICATE KEY UPDATE tanggal_lahir=VALUES(tanggal_lahir), alamat=VALUES(alamat), gender=VALUES(gender)";

        Connection conn = null;
        PreparedStatement psPasien = null;

        try{
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            psPasien = conn.prepareStatement(sqlPasien);
            psPasien.setInt(1, pasien.getId());
            psPasien.setObject(2, pasien.getTanggalLahir());
            psPasien.setString(3, pasien.getAlamat());
            psPasien.setString(4, pasien.getGender());
            psPasien.executeUpdate();

            conn.commit();
            return true;

        }catch(SQLException e){
            e.printStackTrace();
            try{if(conn != null) conn.rollback();}catch(SQLException ex){}
        }finally{
            try{
                if(psPasien != null) psPasien.close();
                if(conn != null) conn.setAutoCommit(true);
            }catch(SQLException e){}
        }
        return false;
    }
    
    public Pasien getById(int id){
        String sql = "SELECT u.*, p.tanggal_lahir, p.alamat, p.gender "
                   + "FROM users u JOIN pasien p ON u.id = p.id "
                   + "WHERE u.id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapResultSet(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public List<Pasien> getAll() {
        List<Pasien> list = new ArrayList<>();

        String sql = "SELECT u.*, p.tanggal_lahir, p.alamat, p.gender "
                   + "FROM users u JOIN pasien p ON u.id = p.id "
                   + "ORDER BY u.id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSet(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    private Pasien mapResultSet(ResultSet rs) throws SQLException{
        Pasien p = new Pasien();

        p.setId(rs.getInt("id"));
        p.setUsername(rs.getString("username"));
        p.setPassword(rs.getString("password"));
        p.setName(rs.getString("name"));
        p.setEmail(rs.getString("email"));
        p.setPhone(rs.getString("phone"));
        p.setRole(rs.getString("role"));

        p.setTanggalLahir(rs.getDate("tanggal_lahir"));
        p.setAlamat(rs.getString("alamat"));
        p.setGender(rs.getString("gender"));

        return p;
    }
}
