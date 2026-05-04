package com.gestor.ui;

import com.gestor.dao.ClienteDAO;
import com.gestor.dao.PedidoDAO;
import com.gestor.model.Cliente;
import com.gestor.model.Pedido;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static ClienteDAO clienteDAO = new ClienteDAO();
    private static PedidoDAO pedidoDAO = new PedidoDAO();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    gestionarClientes();
                    break;
                case 2:
                    gestionarPedidos();
                    break;
                case 3:
                    System.out.println("👋 ¡Hasta luego!");
                    break;
                default:
                    System.out.println("❌ Opción inválida");
            }
        } while (opcion != 3);
    }

    private static void mostrarMenu() {
        System.out.println("\n=== GESTIÓN DE PEDIDOS ===");
        System.out.println("1. Gestionar Clientes");
        System.out.println("2. Gestionar Pedidos");
        System.out.println("3. Salir");
    }

    // ========== GESTIÓN DE CLIENTES ==========
    private static void gestionarClientes() {
        int opcion;
        do {
            System.out.println("\n--- CLIENTES ---");
            System.out.println("1. Alta cliente");
            System.out.println("2. Baja cliente");
            System.out.println("3. Modificar cliente");
            System.out.println("4. Consultar cliente");
            System.out.println("5. Listar todos los clientes");
            System.out.println("6. Volver");
            System.out.print("Opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    altaCliente();
                    break;
                case 2:
                    bajaCliente();
                    break;
                case 3:
                    modificarCliente();
                    break;
                case 4:
                    consultarCliente();
                    break;
                case 5:
                    listarClientes();
                    break;
            }
        } while (opcion != 6);
    }

    private static void altaCliente() {
        System.out.println("\n--- NUEVO CLIENTE ---");
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine();

        Cliente cliente = new Cliente(nombre, email, telefono);
        clienteDAO.create(cliente);
    }

    private static void bajaCliente() {
        System.out.print("\nID del cliente a eliminar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        // Mostrar pedidos del cliente antes de eliminar
        List<Pedido> pedidos = pedidoDAO.readByCliente(id);
        if (!pedidos.isEmpty()) {
            System.out.println("⚠️ Este cliente tiene " + pedidos.size() + " pedido(s):");
            for (Pedido p : pedidos) {
                System.out.println("   - " + p.getDescripcion());
            }
            System.out.print("¿Eliminar también los pedidos? (s/n): ");
            String confirm = scanner.nextLine();
            if (confirm.equalsIgnoreCase("s")) {
                clienteDAO.delete(id);
            } else {
                System.out.println("❌ Eliminación cancelada");
            }
        } else {
            clienteDAO.delete(id);
        }
    }

    private static void modificarCliente() {
        System.out.print("\nID del cliente a modificar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Cliente cliente = clienteDAO.read(id);
        if (cliente != null) {
            System.out.println("Datos actuales: " + cliente);
            System.out.print("Nuevo nombre (" + cliente.getNombre() + "): ");
            String nombre = scanner.nextLine();
            if (!nombre.isEmpty()) cliente.setNombre(nombre);

            System.out.print("Nuevo email (" + cliente.getEmail() + "): ");
            String email = scanner.nextLine();
            if (!email.isEmpty()) cliente.setEmail(email);

            System.out.print("Nuevo teléfono (" + cliente.getTelefono() + "): ");
            String telefono = scanner.nextLine();
            if (!telefono.isEmpty()) cliente.setTelefono(telefono);

            clienteDAO.update(cliente);
        } else {
            System.out.println("❌ Cliente no encontrado");
        }
    }

    private static void consultarCliente() {
        System.out.print("\nID del cliente: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Cliente cliente = clienteDAO.read(id);
        if (cliente != null) {
            System.out.println("📋 Datos del cliente: " + cliente);
            System.out.println("📦 Pedidos del cliente:");
            List<Pedido> pedidos = pedidoDAO.readByCliente(id);
            if (pedidos.isEmpty()) {
                System.out.println("   No tiene pedidos");
            } else {
                for (Pedido p : pedidos) {
                    System.out.println("   " + p);
                }
            }
        } else {
            System.out.println("❌ Cliente no encontrado");
        }
    }

    private static void listarClientes() {
        System.out.println("\n--- LISTA DE CLIENTES ---");
        List<Cliente> clientes = clienteDAO.readAll();
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados");
        } else {
            for (Cliente c : clientes) {
                System.out.println(c);
            }
        }
    }

    // ========== GESTIÓN DE PEDIDOS ==========
    private static void gestionarPedidos() {
        int opcion;
        do {
            System.out.println("\n--- PEDIDOS ---");
            System.out.println("1. Alta pedido");
            System.out.println("2. Baja pedido");
            System.out.println("3. Modificar pedido");
            System.out.println("4. Consultar pedido");
            System.out.println("5. Listar todos los pedidos");
            System.out.println("6. Volver");
            System.out.print("Opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    altaPedido();
                    break;
                case 2:
                    bajaPedido();
                    break;
                case 3:
                    modificarPedido();
                    break;
                case 4:
                    consultarPedido();
                    break;
                case 5:
                    listarPedidos();
                    break;
            }
        } while (opcion != 6);
    }

    private static void altaPedido() {
        System.out.println("\n--- NUEVO PEDIDO ---");
        
        // Mostrar clientes existentes
        System.out.println("Clientes disponibles:");
        List<Cliente> clientes = clienteDAO.readAll();
        if (clientes.isEmpty()) {
            System.out.println("❌ No hay clientes. Crea un cliente primero.");
            return;
        }
        for (Cliente c : clientes) {
            System.out.println("  ID: " + c.getId() + " - " + c.getNombre());
        }

        System.out.print("ID del cliente: ");
        int clienteId = scanner.nextInt();
        scanner.nextLine();

        // Verificar que el cliente existe
        if (clienteDAO.read(clienteId) == null) {
            System.out.println("❌ Cliente no existe");
            return;
        }

        System.out.print("Descripción del pedido: ");
        String descripcion = scanner.nextLine();
        System.out.print("Cantidad: ");
        int cantidad = scanner.nextInt();
        scanner.nextLine();

        Pedido pedido = new Pedido(descripcion, cantidad, LocalDate.now(), clienteId);
        pedidoDAO.create(pedido);
    }

    private static void bajaPedido() {
        System.out.print("\nID del pedido a eliminar: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        pedidoDAO.delete(id);
    }

    private static void modificarPedido() {
        System.out.print("\nID del pedido a modificar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Pedido pedido = pedidoDAO.read(id);
        if (pedido != null) {
            System.out.println("Datos actuales: " + pedido);
            System.out.print("Nueva descripción (" + pedido.getDescripcion() + "): ");
            String descripcion = scanner.nextLine();
            if (!descripcion.isEmpty()) pedido.setDescripcion(descripcion);

            System.out.print("Nueva cantidad (" + pedido.getCantidad() + "): ");
            String cantidadStr = scanner.nextLine();
            if (!cantidadStr.isEmpty()) pedido.setCantidad(Integer.parseInt(cantidadStr));

            pedidoDAO.update(pedido);
        } else {
            System.out.println("❌ Pedido no encontrado");
        }
    }

    private static void consultarPedido() {
        System.out.print("\nID del pedido: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Pedido pedido = pedidoDAO.read(id);
        if (pedido != null) {
            System.out.println("📋 Datos del pedido: " + pedido);
        } else {
            System.out.println("❌ Pedido no encontrado");
        }
    }

    private static void listarPedidos() {
        System.out.println("\n--- LISTA DE PEDIDOS ---");
        List<Pedido> pedidos = pedidoDAO.readAll();
        if (pedidos.isEmpty()) {
            System.out.println("No hay pedidos registrados");
        } else {
            for (Pedido p : pedidos) {
                System.out.println(p);
            }
        }
    }
}