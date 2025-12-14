package com.my.klinikmanager.manager;

import com.my.klinikmanager.model.User;
import com.my.klinikmanager.database.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserManager {
    public boolean insert(User user){
        String sql = "INSERT INTO users(username, password, name, email, phone, role) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getName());
            ps.setString(4, user.getEmail());
            ps.setString(5, user.getPhone());
            ps.setString(6, user.getRole());
            
            int rows = ps.executeUpdate();
            
            if(rows > 0){
                ResultSet rs = ps.getGeneratedKeys();
                if(rs.next()){
                    user.setId(rs.getInt(1));
                }
                return true;
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean update(User user){
        String sql = "UPDATE users SET name = ?, email = ?, phone = ?, password = ? WHERE id = ?";
        
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPhone());
            ps.setString(4, user.getPassword());
            ps.setInt(5, user.getId());
            
            return ps.executeUpdate() > 0;
        }catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public boolean updatePassword(int userId, String newPassword){
        String sql = "UPDATE users SET password = ? WHERE id = ?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, newPassword);
            ps.setInt(2, userId);
            return ps.executeUpdate() > 0;
        } catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean delete(int id){
        String sql = "DELETE FROM users WHERE id = ?";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }
    
    public User getById(int id){
        String sql = "SELECT * FROM users WHERE id = ?";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return mapResultSet(rs);
            }

        }catch(SQLException e){
            e.printStackTrace();
        }
        return null;
    }
    
    public User getByUsername(String username){
        String sql = "SELECT * FROM users WHERE username = ?";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return mapResultSet(rs);
            }

        }catch(SQLException e){
            e.printStackTrace();
        }
        return null;
    }
    
    public List<User> getAllUsers(){
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM users WHERE role != 'Admin' ORDER BY id";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                list.add(mapResultSet(rs));
            }

        }catch(SQLException e){
            e.printStackTrace();
        }
        return list;
    }
    
    public User login(String username, String password){
        String sql = "SELECT * FROM users WHERE username=? AND password=?";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                return new User(
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("role")
                );
            }

        }catch(SQLException e){
            e.printStackTrace();
        }
        return null;
    }
    
    private User mapResultSet(ResultSet rs) throws SQLException{
        User u = new User();
        u.setId(rs.getInt("id"));
        u.setUsername(rs.getString("username"));
        u.setPassword(rs.getString("password"));
        u.setName(rs.getString("name"));
        u.setEmail(rs.getString("email"));
        u.setPhone(rs.getString("phone"));
        u.setRole(rs.getString("role"));
        return u;
    }
}
