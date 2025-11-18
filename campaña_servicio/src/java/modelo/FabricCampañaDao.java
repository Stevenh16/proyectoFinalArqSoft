/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Steven
 */
public class FabricCampañaDao {
    
    public CampañaDao buildCampañaDao(String type){
        if(type.equalsIgnoreCase("MONGO")){
            return new CampañaDaoMongo();
        }
        return new CampañaDaoPostgres();
    }
}
