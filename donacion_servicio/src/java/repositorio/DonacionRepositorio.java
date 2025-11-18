/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repositorio;

import java.util.List;
import modelo.Donacion;
import modelo.DonacionDao;

/**
 *
 * @author Steven
 */
public class DonacionRepositorio {
    private final DonacionDao dao;
    
    public DonacionRepositorio(DonacionDao dao){
        this.dao = dao;
    }
    
    public int save(Donacion c){
        return dao.save(c);
    }
    
    public int update(Donacion c, int id){
        return 0;
    }
    public int delete(int id){
        return 0;
    }
    public Donacion getById(int id){
        return dao.getById(id);
    }
    
    public List<Donacion> getAll(){
        return dao.getAll();
    }
    
    public List<String> getAllTypes(){
        return dao.getAllTypes();
    }
    
}
