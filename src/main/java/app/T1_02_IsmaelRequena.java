package app;

import model.Usuariot1;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class T1_02_IsmaelRequena {

    private static void apagarLogsHibernate() {
        Logger.getLogger("org.hibernate").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.jpa").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.engine").setLevel(Level.OFF);
        Logger root = Logger.getLogger("");
        root.setLevel(Level.SEVERE);
    }

    private static void imprimirLinea(char caracter, int longitud) {
        for (int i = 0; i < longitud; i++) {
            System.out.print(caracter);
        }
        System.out.println();
    }

    private static void imprimirEncabezado() {
        System.out.println("\n");
        imprimirLinea('=', 80);
        System.out.println("                     LISTADO DE USUARIOS");
        System.out.println("                      CIBERLIBRERIAWEB");
        imprimirLinea('=', 80);
        System.out.println();
    }

    private static void imprimirCabeceraTabla() {
        imprimirLinea('-', 80);
        System.out.printf("%-10s %-20s %-30s %-10s%n", 
                         "CÓDIGO", "NOMBRE COMPLETO", "CORREO", "TIPO");
        imprimirLinea('-', 80);
    }

    private static void imprimirUsuario(Usuariot1 u) {
        String nombreCompleto = u.getNomUsua() + " " + u.getApeUsua();
        String tipoUsuario = (u.getIdtipo() == 1) ? "Admin" : "Cliente";
        
        System.out.printf("%-10d %-20s %-30s %-10s%n",
                         u.getCodUsua(),
                         nombreCompleto,
                         u.getUsrUsua(),
                         tipoUsuario);
    }

    private static void imprimirResumen(int total) {
        imprimirLinea('-', 80);
        System.out.printf("TOTAL DE REGISTROS: %d%n", total);
        imprimirLinea('=', 80);
    }

    public static void main(String[] args) {
        
        apagarLogsHibernate();

        EntityManagerFactory emf = null;
        EntityManager em = null;

        try {
            // Crear el EntityManagerFactory
            emf = Persistence.createEntityManagerFactory("mysqlconex");
            em = emf.createEntityManager();

            // Imprimir encabezado
            imprimirEncabezado();

            // ========================================
            // CONSULTA JPQL PARA LISTAR TODOS LOS USUARIOS
            // ========================================
            System.out.println(">>> Ejecutando consulta JPQL...\n");

            String jpql = "SELECT u FROM Usuariot1 u ORDER BY u.codUsua";
            TypedQuery<Usuariot1> query = em.createQuery(jpql, Usuariot1.class);
            List<Usuariot1> listaUsuarios = query.getResultList();

            // Verificar si hay registros
            if (listaUsuarios.isEmpty()) {
                System.out.println("⚠ No se encontraron usuarios en la base de datos.");
                return;
            }

            System.out.println("✓ Consulta ejecutada exitosamente");
            System.out.println("✓ Total de registros encontrados: " + listaUsuarios.size());
            System.out.println();

            // Imprimir cabecera de tabla
            imprimirCabeceraTabla();

            // Imprimir cada usuario
            for (Usuariot1 usuario : listaUsuarios) {
                imprimirUsuario(usuario);
            }

            // Imprimir resumen
            imprimirResumen(listaUsuarios.size());

            System.out.println("\n✓ Listado generado exitosamente\n");

        } catch (Exception e) {
            System.err.println("\n╔════════════════════════════════════════════════╗");
            System.err.println("║              ❌ ERROR AL LISTAR                ║");
            System.err.println("╠════════════════════════════════════════════════╣");
            System.err.println("║ " + e.getMessage());
            System.err.println("╚════════════════════════════════════════════════╝");
            e.printStackTrace();
        } finally {
            // Cerrar recursos
            if (em != null) {
                em.close();
            }
            if (emf != null) {
                emf.close();
            }
            System.out.println("✓ Recursos cerrados correctamente.\n");
        }
    }
}
