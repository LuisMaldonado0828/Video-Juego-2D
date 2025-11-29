import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class ResiduoNoAprovechable here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ResiduoNoAprovechable extends Residuo
{
   public ResiduoNoAprovechable(){
        setTipo("NoAprovechable");
    }
   public void act()
    {
    mover();
    eliminar();
    }
}
