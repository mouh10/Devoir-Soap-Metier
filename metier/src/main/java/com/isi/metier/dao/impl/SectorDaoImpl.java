package com.isi.metier.dao.impl;

import com.isi.metier.config.PGSQLConnection;
import com.isi.metier.dao.SectorDao;
import com.isi.metier.entity.Sector;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SectorDaoImpl implements SectorDao {
    @Override
    public List<Sector> findAll() {
        List<Sector> list = new ArrayList<>();
        String sql = "SELECT id, name FROM sectors";
        try (Connection cn = PGSQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Sector(rs.getInt("id"), rs.getString("name")));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    @Override
    public Sector findById(int id) {
        String sql = "SELECT id, name FROM sectors WHERE id=?";
        try (Connection cn = PGSQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Sector(rs.getInt("id"), rs.getString("name"));
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public int create(Sector sector) {
        String sql = "INSERT INTO sectors(name) VALUES (?)";
        try (Connection cn = PGSQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, sector.getName());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return 0;
    }

    @Override
    public boolean update(Sector sector) {
        String sql = "UPDATE sectors SET name=? WHERE id=?";
        try (Connection cn = PGSQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, sector.getName());
            ps.setInt(2, sector.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM sectors WHERE id=?";
        try (Connection cn = PGSQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
