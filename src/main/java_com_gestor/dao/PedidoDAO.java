package com.gestor.dao;

import com.gestor.db.DatabaseConnection;
import com.gestor.model.Pedido;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO implements DAO<Pedido> {

    @Override
    public void create(Pedido pedido) {
        String sql = "INSERT INTO pedido (descripcion, cantidad, fecha, cliente_id) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, pedido.getDescripcion());
            stmt.setInt(2, pedido.getCantidad());
            stmt.setDate(3, Date.valueOf(pedido.getFecha()));
            stmt.setInt(4, pedido.getClienteId());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                pedido.setId(rs.getInt(1));
            }
            System.out.println("✅ Pedido creado con ID: " + pedido.getId());
        } catch (SQLException e) {
            System.err.println("❌ Error al crear pedido: " + e.getMessage());
        }
    }

    @Override
    public Pedido read(int id) {
        String sql = "SELECT * FROM pedido WHERE id = ?";
        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Pedido(
                    rs.getInt("id"),
                    rs.getString("descripcion"),
                    rs.getInt("cantidad"),
                    rs.getDate("fecha").toLocalDate(),
                    rs.getInt("cliente_id")
                );
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al leer pedido: " + e.getMessage());
        }
        return null;
    }

    @Override
    public void update(Pedido pedido) {
        String sql = "UPDATE pedido SET descripcion = ?, cantidad = ?, fecha = ?, cliente_id = ? WHERE id = ?";
        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            stmt.setString(1, pedido.getDescripcion());
            stmt.setInt(2, pedido.getCantidad());
            stmt.setDate(3, Date.valueOf(pedido.getFecha()));
            stmt.setInt(4, pedido.getClienteId());
            stmt.setInt(5, pedido.getId());
            int filas = stmt.executeUpdate();
            if (filas > 0) {
                System.out.println("✅ Pedido actualizado correctamente");
            } else {
                System.out.println("⚠️ No se encontró pedido con ID: " + pedido.getId());
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al actualizar pedido: " + e.getMessage());
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM pedido WHERE id = ?";
        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, id);
            int filas = stmt.executeUpdate();
            if (filas > 0) {
                System.out.println("✅ Pedido eliminado correctamente");
            } else {
                System.out.println("⚠️ No se encontró pedido con ID: " + id);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar pedido: " + e.getMessage());
        }
    }

    @Override
    public List<Pedido> readAll() {
        List<Pedido> pedidos = new ArrayList<>();
        String sql = "SELECT * FROM pedido";
        try (Statement stmt = DatabaseConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Pedido p = new Pedido(
                    rs.getInt("id"),
                    rs.getString("descripcion"),
                    rs.getInt("cantidad"),
                    rs.getDate("fecha").toLocalDate(),
                    rs.getInt("cliente_id")
                );
                pedidos.add(p);
            }
            System.out.println("📋 Se encontraron " + pedidos.size() + " pedidos");
        } catch (SQLException e) {
            System.err.println("❌ Error al listar pedidos: " + e.getMessage());
        }
        return pedidos;
    }

    // Método extra: obtener pedidos por cliente
    public List<Pedido> readByCliente(int clienteId) {
        List<Pedido> pedidos = new ArrayList<>();
        String sql = "SELECT * FROM pedido WHERE cliente_id = ?";
        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, clienteId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Pedido p = new Pedido(
                    rs.getInt("id"),
                    rs.getString("descripcion"),
                    rs.getInt("cantidad"),
                    rs.getDate("fecha").toLocalDate(),
                    rs.getInt("cliente_id")
                );
                pedidos.add(p);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al listar pedidos por cliente: " + e.getMessage());
        }
        return pedidos;
    }
}