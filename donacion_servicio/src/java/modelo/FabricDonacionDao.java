/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Steven
 */
public class FabricDonacionDao {
    public DonacionDao buildCampañaDao(String type){
        if(type.equalsIgnoreCase("MONGO")){
            return new DonacionDaoMongo();
        }
        return new DonacionDaoPostgres();
    }
}
