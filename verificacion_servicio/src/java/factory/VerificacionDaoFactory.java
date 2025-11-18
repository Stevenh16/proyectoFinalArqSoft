/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory;

import dao.VerificacionDaoPostgres;
import dao.VerificacionDaoMongo;
import dao.VerificacionDaoMysql;
import dao.VerificacionDao;
import java.sql.SQLException;

/**
 *
 * @author Usuario
 */
public class VerificacionDaoFactory {
        public static VerificacionDao dao(String tipoDao) throws SQLException{
                switch (tipoDao.toLowerCase()) {
            case "postgre":
                return new VerificacionDaoPostgres(tipoDao);
            case "mysql":
                return new VerificacionDaoMysql(tipoDao);
            case "mongo":
                return new VerificacionDaoMongo(tipoDao);               
            default:
                throw new AssertionError();
        }
    }
}
