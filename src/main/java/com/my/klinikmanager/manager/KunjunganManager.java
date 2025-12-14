package com.my.klinikmanager.manager;

import com.my.klinikmanager.database.DBConnection;
import com.my.klinikmanager.model.Kunjungan;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

public class KunjunganManager {
    private final Connection externalConn;

    public KunjunganManager() {
        this.externalConn = null;
    }

    public KunjunganManager(Connection conn) {
        this.externalConn = conn;
    }

    public boolean insert(Kunjungan k) {
        String sql = "INSERT INTO kunjungan (pasien_id, dokter_id, tanggal, jam, keluhan, diagnosis, obat, status) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = acquire();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, k.getPasienId());
            ps.setInt(2, k.getDokterId());
            ps.setDate(3, Date.valueOf(k.getTanggal()));
            ps.setTime(4, Time.valueOf(k.getJam()));
            ps.setString(5, k.getKeluhan());
            ps.setString(6, k.getDiagnosis());
            ps.setString(7, k.getObat());
            ps.setString(8, k.getStatus());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(Kunjungan k) {
        String sql = "UPDATE kunjungan SET pasien_id=?, dokter_id=?, tanggal=?, jam=?, diagnosis=?, obat=?, status=? "
                   + "WHERE id=?";

        try (Connection conn = acquire();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, k.getPasienId());
            ps.setInt(2, k.getDokterId());
            ps.setDate(3, Date.valueOf(k.getTanggal()));
            ps.setTime(4, Time.valueOf(k.getJam()));
            ps.setString(5, k.getDiagnosis());
            ps.setString(6, k.getObat());
            ps.setString(7, k.getStatus());
            ps.setInt(8, k.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateStatus(int id, String status) {
        String sql = "UPDATE kunjungan SET status=? WHERE id=?";
        try (Connection conn = acquire();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM kunjungan WHERE id=?";

        try (Connection conn = acquire();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Kunjungan getById(int id) {
        String sql = "SELECT * FROM kunjungan WHERE id=?";

        try (Connection conn = acquire();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return map(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Kunjungan> getAll() {
        List<Kunjungan> list = new ArrayList<>();
        String sql = "SELECT * FROM kunjungan ORDER BY created_at DESC";

        try (Connection conn = acquire();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(map(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Kunjungan> getByPasienId(int pasienId) {
        List<Kunjungan> list = new ArrayList<>();
        String sql = "SELECT * FROM kunjungan WHERE pasien_id=? ORDER BY tanggal DESC, jam DESC";

        try (Connection conn = acquire();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, pasienId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(map(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Kunjungan> getByDokterId(int dokterId) {
        List<Kunjungan> list = new ArrayList<>();
        String sql = "SELECT * FROM kunjungan WHERE dokter_id=? ORDER BY tanggal DESC, jam DESC";

        try (Connection conn = acquire();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, dokterId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(map(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    private Kunjungan map(ResultSet rs) throws SQLException {
        return new Kunjungan(
                rs.getInt("id"),
                rs.getInt("pasien_id"),
                rs.getInt("dokter_id"),
                rs.getDate("tanggal").toLocalDate(),
                rs.getTime("jam").toLocalTime(),
                rs.getString("keluhan"),
                rs.getString("diagnosis"),
                rs.getString("obat"),
                rs.getString("status")
        );
    }

    private Connection acquire() throws SQLException {
        return externalConn != null ? externalConn : DBConnection.getConnection();
    }
}
