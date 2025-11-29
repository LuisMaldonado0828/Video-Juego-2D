import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Puntos here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Puntos extends Actor
{
    private int cantidadPuntos;
    
    public Puntos(){
        this.cantidadPuntos = 0;
        setImage(new GreenfootImage("Puntos: "+ cantidadPuntos ,50, Color.GREEN, Color.BLACK));
    }
    
    public int getCantidadPuntos(){
        return this.cantidadPuntos;
    }
    
    public void setCantidadPuntos(int nuevaCantidad){
        this.cantidadPuntos = nuevaCantidad ;
    }

    public void act()
    {
        setImage(new GreenfootImage("Puntos: "+ cantidadPuntos, 50, Color.GREEN, Color.BLACK));
    }
}
