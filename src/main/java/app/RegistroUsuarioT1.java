package app;

import model.Usuariot1;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.time.LocalDate;
import java.util.logging.Level;
import java.util.logging.Logger;

public class RegistroUsuarioT1 {

    private static void apagarLogsHibernate() {
        Logger.getLogger("org.hibernate").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.jpa").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.engine").setLevel(Level.OFF);
        Logger root = Logger.getLogger("");
        root.setLevel(Level.SEVERE);
    }

    private static void imprimirUsuario(Usuariot1 u) {
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║     USUARIO REGISTRADO EXITOSAMENTE           ║");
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

            // Iniciar la transacción
            em.getTransaction().begin();

            // Crear nuevo usuario con los datos del estudiante
            Usuariot1 usuario = new Usuariot1(
                    "Ismael",                      // Nombre del estudiante
                    "Requena",                     // Apellido del estudiante
                    "irequena@gmail.com",          // Correo electrónico
                    "password123",                 // Contraseña
                    LocalDate.of(1997, 7, 10),     // Fecha de nacimiento
                    2,                             // Tipo: 2 = cliente
                    1                              // Estado: 1 = activo
            );

            // Persistir el usuario en la base de datos
            em.persist(usuario);

            // Confirmar la transacción
            em.getTransaction().commit();

            // Mostrar confirmación en consola
            imprimirUsuario(usuario);

        } catch (Exception e) {
            // Si hay error, hacer rollback
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.err.println("╔════════════════════════════════════════════════╗");
            System.err.println("║              ERROR AL REGISTRAR                ║");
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