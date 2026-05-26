import com.microsoft.sqlserver.jdbc.SQLServerDataSource;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        DataSource dataSource = createDataSource();

        try(Connection connection = dataSource.getConnection()) {
            System.out.println("Uspjesno spojeni na bazu!");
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
}
