package com.my.klinikmanager.manager;

import com.my.klinikmanager.model.JadwalDokter;
import com.my.klinikmanager.database.DBConnection;
import java.sql.*;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class JadwalManager {
    public boolean insert(JadwalDokter j) {
        String sql = "INSERT INTO jadwal_dokter (dokter_id, hari, jam_mulai, jam_selesai) VALUES (?, ?, ?, ?)";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1, j.getDokterId());
            ps.setString(2, j.getHari());
            ps.setTime(3, Time.valueOf(j.getJamMulai()));
            ps.setTime(4, Time.valueOf(j.getJamSelesai()));

            return ps.executeUpdate() > 0;
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean update(JadwalDokter j) {
        String sql = "UPDATE jadwal_dokter SET hari=?, jam_mulai=?, jam_selesai=? WHERE id=?";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1, j.getHari());
            ps.setTime(2, Time.valueOf(j.getJamMulai()));
            ps.setTime(3, Time.valueOf(j.getJamSelesai()));
            ps.setInt(4, j.getId());

            return ps.executeUpdate() > 0;
        }catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean delete(int id){
        String sql = "DELETE FROM jadwal_dokter WHERE id=?";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        }catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }
    
    public List<JadwalDokter> getByDokterId(int dokterId) {
        List<JadwalDokter> list = new ArrayList<>();
        String sql = "SELECT * FROM jadwal_dokter WHERE dokter_id=? ORDER BY hari";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1, dokterId);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                list.add(mapResultSet(rs));
            }

        }catch(Exception e){
            e.printStackTrace();
        }
        return list;
    }
    
    public List<JadwalDokter> getAll() {
        List<JadwalDokter> list = new ArrayList<>();
        String sql = "SELECT * FROM jadwal_dokter ORDER BY dokter_id, hari";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){

            while(rs.next()){
                list.add(mapResultSet(rs));
            }

        }catch(SQLException e){
            e.printStackTrace();
        }
        return list;
    }
    
    private JadwalDokter mapResultSet(ResultSet rs) throws SQLException{
        return new JadwalDokter(
                rs.getInt("id"),
                rs.getInt("dokter_id"),
                rs.getString("hari"),
                rs.getTime("jam_mulai").toLocalTime(),
                rs.getTime("jam_selesai").toLocalTime()
        );
    }
}
