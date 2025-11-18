/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory;
import dao.RolDao;
import dao.connection.DataBaseConnection;
import dao.UsurioDao;
import dao.UsuarioDaoPostgre;
import dao.UsuarioDaoMongo;
import java.sql.SQLException;
import dao.RolDaoMongo;
import dao.RolDaoMongo;
import dao.RolDaoMysql;
import dao.RolDaoPostgre;
import dao.RolDaoPostgre;
import dao.UsuarioDaoMongo;
import dao.UsuarioDaoMySql;
import dao.UsuarioDaoPostgre;
import dao.UsurioDao;

/**
 *
 * @author Usuario
 */
public class DaoFactory {
    public static UsurioDao getUsuario(String tipo) throws SQLException{
        DataBaseConnection conn = DataBaseConnectionFactory.connection(tipo);
        switch(tipo.toLowerCase()){
            case "postgre" -> {
                return new UsuarioDaoPostgre(conn);
            }
            case "mysql" -> {
                return new UsuarioDaoMySql(conn);
            }
            case "mongo" ->{
                return new UsuarioDaoMongo(conn);
            }
            default -> throw new IllegalArgumentException("tipo de dao no soportado: "+ tipo);
        }
    }
    public static RolDao getRol(String tipo) throws SQLException{
        DataBaseConnection conn = DataBaseConnectionFactory.connection(tipo);
        switch(tipo.toLowerCase()){
            case "postgre" -> {
                return new RolDaoPostgre(conn);
            }
            case "mysql" -> {
                return new RolDaoMysql(conn);
            }
            case "mongo" -> {
                return new RolDaoMongo(conn);
            }
            default -> throw new IllegalArgumentException("tipo de dao no soportado: "+tipo);
        }
    }
    
}
