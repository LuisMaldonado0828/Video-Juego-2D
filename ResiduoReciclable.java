import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class ResiduoReciclable here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ResiduoReciclable extends Residuo
{
     public ResiduoReciclable(){
        setTipo("Reciclable");
    }
    public void act()
    {
        mover();
        eliminar();
    }
}
