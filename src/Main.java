import com.microsoft.sqlserver.jdbc.SQLServerDataSource;

import javax.sql.DataSource;
import java.sql.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DataSource dataSource = createDataSource();

        try(Connection connection = dataSource.getConnection()) {
            System.out.println("Uspjesno spojeni na bazu!");
            menu(connection);
        } catch (SQLException e) {
            System.err.println("Greska prilikom spajanja na bazu");
            e.printStackTrace();
        }
    }

    private static DataSource createDataSource() {
        SQLServerDataSource dataSource = new SQLServerDataSource();
        dataSource.setServerName("localhost");
        dataSource.setDatabaseName("JavaAdv");
        dataSource.setUser("sa");
        dataSource.setPassword("SQL");
        dataSource.setTrustServerCertificate(true);
        dataSource.setEncrypt(false);
        dataSource.setPortNumber(50202);
        return dataSource;
    }

    private static void menu(Connection conn) {
        Scanner input = new Scanner(System.in);

        int opcija = 0;

        try {

            do {
                System.out.println("Odaberite opciju.\n");
                System.out.println("1 - novi polaznik\n2 - novi program obrazovanja\n3 - upis polaznika\n" +
                        "4 - prebacivanje polaznika na drugi program\n5 - ispis polaznika za zadani program\n6 - kraj");

                opcija = input.nextInt();
                input.nextLine();

                switch (opcija) {
                    case 1:
                        createPolaznik(conn, input);
                        break;
                    case 2:
                        createPo(conn, input);
                        break;
                    case 3:
                        enrollPolaznik(conn, input);
                        break;
                    case 4:
                        switchPolaznikProgram(conn, input);
                        break;
                    case 5:
                        selectPolaznikOnPo(conn, input);
                        break;
                    case 6:
                        input.close();
                        break;
                    default:
                        System.out.println("Pogresan unos!");
                }
            } while (opcija != 6);

        } catch(InputMismatchException e) {
            System.out.println("Unos mora biti broj.");
        }
    }

    public static void createPolaznik(Connection conn, Scanner input) {
        try(CallableStatement cs = conn.prepareCall("{CALL unosPolaznika(?,?)}")) {

            System.out.println("Upisite ime polaznika.");
            String name = input.nextLine();

            System.out.println("Unesite prezime polaznika.");
            String prezime = input.nextLine();

            cs.setString(1, name);
            cs.setString(2, prezime);

            cs.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Greška prilikom spajanja na bazu!");
            e.printStackTrace();
        }
    }

    public static void createPo(Connection conn, Scanner input) {
        try(CallableStatement cs = conn.prepareCall("{CALL unosPO(?,?)}")) {

            System.out.println("Upisite naziv programa.");
            String name = input.nextLine();

            System.out.println("Unesite kolicinu CSVET.");
            int CSVET = input.nextInt();
            input.nextLine();

            cs.setString(1, name);
            cs.setInt(2, CSVET);

            cs.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Greška prilikom spajanja na bazu!");
            e.printStackTrace();
        }
    }

    public static void enrollPolaznik(Connection conn, Scanner input) {
        try(CallableStatement cs = conn.prepareCall("{CALL upisPolaznika(?,?)}")) {

            System.out.println("Upisite id polaznika.");
            int polaznikId = input.nextInt();
            input.nextLine();

            System.out.println("Unesite id programa.");
            int programId = input.nextInt();
            input.nextLine();

            cs.setInt(1, polaznikId);
            cs.setInt(2, programId);

            cs.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Greška prilikom spajanja na bazu!");
            e.printStackTrace();
        }
    }

    public static void switchPolaznikProgram(Connection conn, Scanner input) {
        try(CallableStatement cs = conn.prepareCall("{CALL prebacivanjePolaznika(?,?)}")) {

            System.out.println("Upisite id polaznika.");
            int polaznikId = input.nextInt();
            input.nextLine();

            System.out.println("Unesite id novog programa.");
            int programId = input.nextInt();
            input.nextLine();

            cs.setInt(1, polaznikId);
            cs.setInt(2, programId);

            cs.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Greška prilikom spajanja na bazu!");
            e.printStackTrace();
        }
    }

    public static void selectPolaznikOnPo(Connection conn, Scanner input) {
        try(CallableStatement cs = conn.prepareCall("{CALL ispisPolaznikaNaPo(?)}")) {

            System.out.println("Upisite id programa.");
            int programId = input.nextInt();
            input.nextLine();

            cs.setInt(1, programId);

            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                System.out.printf("%s %s %s %d\n", rs.getString("Ime"),
                        rs.getString("Prezime"),
                        rs.getString("Naziv"),
                        rs.getInt("CSVET"));
            }

            rs.close();
        } catch (SQLException e) {
            System.err.println("Greška prilikom spajanja na bazu!");
            e.printStackTrace();
        }
    }
}
