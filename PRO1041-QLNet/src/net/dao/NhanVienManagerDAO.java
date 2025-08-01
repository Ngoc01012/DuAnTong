package net.dao;

import java.sql.*;
import java.util.*;
import net.entity.NhanVien;
import net.utils.ketNoiDB;

public class NhanVienManagerDAO {

    public static int insert(NhanVien nv) {
        String sql = "INSERT INTO nhanVien VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ketNoiDB.getConnectDB();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, nv.getIdNhanVien());
            ps.setString(2, nv.getTenNhanVien());
            ps.setString(3, nv.getTenDangNhapNhanVien());
            ps.setString(4, nv.getMatKhauNhanVien());
            ps.setBoolean(5, nv.isVaiTro());

            int ketQua = ps.executeUpdate();
            return ketQua;
        } 
        catch (Exception e) {

            return 0;
        }
    }

    public static void update(NhanVien nv) {
        String sql = "UPDATE nhanVien SET tenNhanVien=?, tenDangNhapNhanVien=?, matKhauNhanVien=?, vaiTro=? WHERE IdNhanVien=?";
        try (Connection con = ketNoiDB.getConnectDB();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nv.getTenNhanVien());
            ps.setString(2, nv.getTenDangNhapNhanVien());
            ps.setString(3, nv.getMatKhauNhanVien());
            ps.setBoolean(4, nv.isVaiTro());
            ps.setInt(5, nv.getIdNhanVien());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int delete(int id) {
        String sql = "DELETE FROM nhanVien WHERE IdNhanVien=?";
        try (Connection con = ketNoiDB.getConnectDB();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
           int ketqua =  ps.executeUpdate();
           return ketqua;
        } catch (Exception e) {
            e.printStackTrace();
            
            return 0;
        }
    }

    public static List<NhanVien> findAll() {
        List<NhanVien> list = new ArrayList<>();
        String sql = "SELECT * FROM nhanVien";
        try (Connection con = ketNoiDB.getConnectDB();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery();) {
            while (rs.next()) {
                int IdNhanVien = rs.getInt("IdNhanVien");                  
                String tenNhanVien = rs.getString("tenNhanVien");
                String tenDangNhapNhanVien = rs.getString("tenDangNhapNhanVien");
                String matKhauNhanVien = rs.getString("matKhauNhanVien");
                Boolean vaiTro = rs.getBoolean("vaiTro");                
                
                NhanVien nhanVien = new NhanVien(IdNhanVien, tenNhanVien, tenDangNhapNhanVien, matKhauNhanVien, vaiTro);
                list.add(nhanVien);
            }
            return list;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
