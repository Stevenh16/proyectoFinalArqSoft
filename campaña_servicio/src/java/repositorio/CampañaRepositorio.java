/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repositorio;

import java.util.List;
import modelo.Campaña;
import modelo.CampañaDao;

/**
 *
 * @author Steven
 */
public class CampañaRepositorio {
    private final CampañaDao dao;
    
    public CampañaRepositorio(CampañaDao dao){
        this.dao = dao;
    }
    
    public int save(Campaña c){
        return dao.save(c);
    }
    
   public int update(Campaña c, int id){
       return dao.update(c, id);
   }
   
   public int delete(int id){
       return dao.delete(id);
   }
   
   public Campaña getById(int id){
       return dao.getById(id);
   }
   
   public List<Campaña> getAll(){
       return dao.getAll();
   }
   
}
