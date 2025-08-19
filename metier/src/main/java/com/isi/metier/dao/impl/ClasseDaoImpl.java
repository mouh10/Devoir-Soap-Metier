package com.isi.metier.dao.impl;

import com.isi.metier.config.PGSQLConnection;
import com.isi.metier.dao.ClasseDao;
import com.isi.metier.entity.Classe;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClasseDaoImpl implements ClasseDao {
    @Override
    public List<Classe> findAll() {
        List<Classe> list = new ArrayList<>();
        String sql = "SELECT id, name, sector_id FROM classes";
        try (Connection cn = PGSQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Classe(rs.getInt("id"), rs.getString("name"), (Integer) rs.getObject("sector_id")));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    @Override
    public Classe findById(int id) {
        String sql = "SELECT id, name, sector_id FROM classes WHERE id=?";
        try (Connection cn = PGSQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Classe(rs.getInt("id"), rs.getString("name"), (Integer) rs.getObject("sector_id"));
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public int create(Classe classe) {
        String sql = "INSERT INTO classes(name, sector_id) VALUES (?, ?)";
        try (Connection cn = PGSQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, classe.getName());
            if (classe.getSectorId() == null) ps.setNull(2, Types.INTEGER);
            else ps.setInt(2, classe.getSectorId());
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
    public boolean update(Classe classe) {
        String sql = "UPDATE classes SET name=?, sector_id=? WHERE id=?";
        try (Connection cn = PGSQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, classe.getName());
            if (classe.getSectorId() == null) ps.setNull(2, Types.INTEGER);
            else ps.setInt(2, classe.getSectorId());
            ps.setInt(3, classe.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM classes WHERE id=?";
        try (Connection cn = PGSQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Classe> findBySectorId(int sectorId) {
        List<Classe> list = new ArrayList<>();
        String sql = "SELECT id, name, sector_id FROM classes WHERE sector_id=?";
        try (Connection cn = PGSQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, sectorId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Classe(rs.getInt("id"), rs.getString("name"), (Integer) rs.getObject("sector_id")));
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return list;
    }
}
