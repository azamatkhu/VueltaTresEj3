import java.sql.*;
import java.util.Scanner;

public class VueltaTresEj3 {
    public static void main(String[] args) {
        try (Connection connection = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:xe",
                "RIBERA",
                "ribera"
        )) {
            System.out.println("Conectado!");

            Scanner sc = new Scanner(System.in);
            int opcion = -1;
            // Manejo del menu en bucle de while
            while(opcion !=0 ) {
                System.out.println("--- MENU ---");
                System.out.println("1. Insertar nueva incidencia");
                System.out.println("2. Mostrar todas las incidencias");
                System.out.println("3. Mostrar incidencias de un ciclista");
                System.out.println("0. Salir");
                System.out.print("Seleccione una opción: ");
                opcion = sc.nextInt();
                sc.nextLine();

                // Manejamos con switch los opciones del menu
                switch (opcion) {
                    case 1:
                        // En caso 1, se pide ID de ciclista y numero de etapa. Con un metodo auxiliar comprobar() se comprueba si existen estos datos en la tabla. 
                        // Despues, se inserta todo esto en la tabla incidencia.
                        connection.setAutoCommit(false);

                        System.out.print("Escribe ID del ciclista: ");
                        int idCiclista = sc.nextInt();

                        System.out.print("Escribe numero de etapa: ");
                        int etapa = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Escribe tipo de incidencia: ");
                        String tipo = sc.nextLine();

                        if (!comprobar(connection, "ciclista", "id_ciclista", idCiclista)) {
                            System.out.println("El ciclista no existe.");
                            break;
                        }

                        if (!comprobar(connection, "etapa", "numero", etapa)) {
                            System.out.println("La etapa no existe.");
                            break;
                        }

                        String sqlParaInsertar = "INSERT INTO incidencia (id_ciclista, numero_etapa, tipo) VALUES (?, ?, ?)";

                        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlParaInsertar)) {
                            preparedStatement.setInt(1, idCiclista);
                            preparedStatement.setInt(2, etapa);
                            preparedStatement.setString(3, tipo);
                            preparedStatement.executeUpdate();

                            connection.commit();
                            System.out.println("Incidencia ha sido registrada!");
                            break;

                        } catch (SQLException e) {
                            connection.rollback();
                            System.out.println("Error al hacer la incidencia.");
                            break;
                        }
                    case 2:
                        // En caso 2, simplemente ejecuta una consulta que se he encargado en sacar las incidencias de la tabla 
                        // y con un ResultSet se muestran por la pantalla.
                        String sqlParaSacar = "SELECT INCIDENCIA.id_incidencia, CICLISTA.nombre, INCIDENCIA.numero_etapa, INCIDENCIA.tipo " +
                                "FROM INCIDENCIA JOIN CICLISTA ON INCIDENCIA.id_ciclista = CICLISTA.id_ciclista";

                        Statement statement = connection.createStatement();
                        ResultSet rs = statement.executeQuery(sqlParaSacar);

                        System.out.println("Lista de incidencias: ");
                        while (rs.next()) {
                            System.out.println("[" + rs.getInt("id_incidencia") + "] " + rs.getString("nombre") + " - Etapa " + rs.getInt("numero_etapa") + " - " + rs.getString("tipo"));
                        }

                        break;
                    case 3:
                        // En caso 3, se pide ID del ciclista y con esta ID se saca las incidencias.
                        System.out.print("Escribe ID del ciclista: ");
                        int id = sc.nextInt();

                        String sqlMostrar = "SELECT id_incidencia, numero_etapa, tipo FROM incidencia " +
                                "WHERE id_ciclista = ? ORDER BY numero_etapa";

                        try (PreparedStatement pstmt = connection.prepareStatement(sqlMostrar)) {
                            pstmt.setInt(1, id);
                            ResultSet rs2 = pstmt.executeQuery();

                            System.out.println("INCIDENCIAS DEL CICLISTA " + id + ":");
                            while (rs2.next()) {
                                System.out.println("ID: " + rs2.getInt("id_incidencia"));
                                System.out.println("Numero: " + rs2.getInt("numero_etapa"));
                                System.out.println("Tipo: " + rs2.getString("tipo"));
                            }
                        } catch (SQLException e) {
                            System.out.println(e.getMessage());
                        }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // Un metodo auxiliar para comprabar las columnas en tabla
    public static boolean comprobar(Connection conexion, String tabla, String columna, int id) throws SQLException {
        String comprobar = "SELECT COUNT(*) FROM " + tabla + " WHERE " + columna + " = ?";
        PreparedStatement psDeComprueba = conexion.prepareStatement(comprobar);
        psDeComprueba.setInt(1, id);

        try (ResultSet rsDeComprueba = psDeComprueba.executeQuery()) {
            if (rsDeComprueba.next()) {
                int numero = rsDeComprueba.getInt(1);
                return numero > 0;
            }
        }
        return false;
    }
}
