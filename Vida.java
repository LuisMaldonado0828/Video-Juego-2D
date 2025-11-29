import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Vida here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Vida extends Actor
{
    private int numeroVida;
    
    public Vida(){
        this.numeroVida = 5;
        setImage(new GreenfootImage("Vida: "+ numeroVida ,50, Color.GREEN, Color.BLACK));
    }
    
    public int getNumeroVida(){
        return this.numeroVida;
    }
    
    public void setNumeroVida(int nuevaCantidadVida){
        this.numeroVida = nuevaCantidadVida ;
    }

    public void act()
    {
        setImage(new GreenfootImage("Vida: "+ numeroVida ,50, Color.GREEN, Color.BLACK));
    }
}
