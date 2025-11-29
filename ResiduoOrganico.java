import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class ResiduoOrganico here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ResiduoOrganico extends Residuo{

    public ResiduoOrganico(){
        setTipo("Organico");
    }
    
    public void act(){
        mover();
        eliminar();
    }
    
}
