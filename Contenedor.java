import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Contenedor here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Contenedor extends Actor
{
    private String tipo;
    
    public Contenedor(){
        this.tipo = "Organico";
    }
    
    public String getTipo(){
        return this.tipo;
    }
    
   public void setTipo(String nuevoTipo){
    this.tipo = nuevoTipo;
    }
    
}
