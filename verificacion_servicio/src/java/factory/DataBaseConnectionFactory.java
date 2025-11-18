/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory;

import java.sql.SQLException;
import dao.connection.DatabaseConnection;
import dao.connection.MongoConnection;
import dao.connection.MysqlConnection;
import dao.connection.PostgreConnection;
/**
 *
 * @author Usuario
 */
public class DataBaseConnectionFactory {
            public static DatabaseConnection connection(String tipoDb) throws SQLException{
        switch (tipoDb.toLowerCase()) {
            case "postgre":
                return new PostgreConnection();
            case "mysql":
                return new MysqlConnection();
            case "mongo":
                return new MongoConnection();
               
            default:
                throw new AssertionError();
        }
    }
}
