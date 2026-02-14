package app;

import model.Usuariot1;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.time.LocalDate;
import java.util.logging.Level;
import java.util.logging.Logger;

public class T1_01_IsmaelRequena {

    private static void apagarLogsHibernate() {
        Logger.getLogger("org.hibernate").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.jpa").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.engine").setLevel(Level.OFF);
        Logger root = Logger.getLogger("");
        root.setLevel(Level.SEVERE);
    }

    private static void imprimirUsuario(Usuariot1 u, String titulo) {
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.printf("║  %-44s  ║%n", titulo);
        System.out.println("╠════════════════════════════════════════════════╣");
        System.out.printf("║ Código      : %-32d║%n", u.getCodUsua());
        System.out.printf("║ Nombre      : %-32s║%n", u.getNomUsua());
        System.out.printf("║ Apellido    : %-32s║%n", u.getApeUsua());
        System.out.printf("║ Correo      : %-32s║%n", u.getUsrUsua());
        System.out.printf("║ Clave       : %-32s║%n", u.getClaUsua());
        System.out.printf("║ Fecha nac.  : %-32s║%n", u.getFnaUsua());
        System.out.printf("║ Tipo        : %-32d║%n", u.getIdtipo());
        System.out.printf("║ Estado      : %-32d║%n", u.getEstUsua());
        System.out.println("╚════════════════════════════════════════════════╝");
    }

    public static void main(String[] args) {
        
        apagarLogsHibernate();

        EntityManagerFactory emf = null;
        EntityManager em = null;

        try {
            // Crear el EntityManagerFactory
            emf = Persistence.createEntityManagerFactory("mysqlconex");
            em = emf.createEntityManager();

            // ========================================
            // PASO 1: BUSCAR EL USUARIO A ACTUALIZAR
            // ========================================
            System.out.println("\n>>> Buscando usuario a actualizar...\n");
            
            // Buscar el usuario con código 5 (el que registramos anteriormente)
            Integer codigoUsuario = 3; // Cambiar según el código generado
            Usuariot1 usuario = em.find(Usuariot1.class, codigoUsuario);

            if (usuario == null) {
                System.err.println("❌ ERROR: No se encontró usuario con código " + codigoUsuario);
                return;
            }

            // Mostrar datos ANTES de actualizar
            imprimirUsuario(usuario, "DATOS ANTES DE LA ACTUALIZACIÓN");

            // ========================================
            // PASO 2: MODIFICAR LOS DATOS DEL USUARIO
            // ========================================
            System.out.println("\n>>> Modificando datos del usuario...\n");

            // Modificar el apellido (dato identificable del estudiante)
            usuario.setApeUsua("Requena Actualizado");
            
            // Modificar el correo electrónico (segundo campo)
            usuario.setUsrUsua("ismael.requena@cibertec.edu.pe");
            
            // Modificar un campo adicional (fecha de nacimiento)
            usuario.setFnaUsua(LocalDate.of(1999, 8, 20));

            // ========================================
            // PASO 3: ACTUALIZAR CON MERGE()
            // ========================================
            em.getTransaction().begin();
            
            // Utilizar merge() para actualizar el registro
            Usuariot1 usuarioActualizado = em.merge(usuario);
            
            em.getTransaction().commit();

            // ========================================
            // PASO 4: MOSTRAR CONFIRMACIÓN
            // ========================================
            System.out.println("\n✓ ACTUALIZACIÓN EXITOSA\n");
            
            // Mostrar datos DESPUÉS de actualizar
            imprimirUsuario(usuarioActualizado, "DATOS DESPUÉS DE LA ACTUALIZACIÓN");

            // Mensaje de confirmación adicional
            System.out.println("\n╔════════════════════════════════════════════════╗");
            System.out.println("║        ✓ REGISTRO ACTUALIZADO EXITOSAMENTE     ║");
            System.out.println("╠════════════════════════════════════════════════╣");
            System.out.println("║ Se actualizaron los siguientes campos:        ║");
            System.out.println("║  • Apellido: Requena Actualizado              ║");
            System.out.println("║  • Correo: ismael.requena@cibertec.edu.pe     ║");
            System.out.println("║  • Fecha de nacimiento: 1999-08-20            ║");
            System.out.println("╚════════════════════════════════════════════════╝");

        } catch (Exception e) {
            // Si hay error, hacer rollback
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.err.println("\n╔════════════════════════════════════════════════╗");
            System.err.println("║           ❌ ERROR AL ACTUALIZAR               ║");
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
            System.out.println("\n✓ Recursos cerrados correctamente.");
        }
    }
}