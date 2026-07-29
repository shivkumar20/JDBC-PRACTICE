package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {
    
    private static String url = "jdbc:sqlserver://SHIV:1434;"+
            "databaseName=student;"+
            "encrypt=true;"+
            "trustServerCertificate=true;"+
            "user=shivkumar;"+
            "password =Shiv@899757";
    
    public static Connection getConnection() throws Exception{
        return DriverManager.getConnection(url);
    }
}
