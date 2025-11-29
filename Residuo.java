import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Residuo here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public abstract class Residuo extends Actor
{
    private String tipo;
    private int cantidad;
    
    public Residuo(){
        this.tipo = null;
        this.cantidad = 0;
    }
    
    public String getTipo(){
        return this.tipo;
    }
    
    public void setTipo(String nuevoTipo){
         this.tipo = nuevoTipo;
    }
    
    public int getCantidad(){
        return this.cantidad;
    }
    
    public void setCantidad(int nuevaCantidad){
         this.cantidad = nuevaCantidad;
    }
    
    public void mover(){
        //move(5);
        setLocation(getX(),getY() + 3);
    }
    
    public void eliminar(){
        int lim = getWorld().getHeight();
        if(getY() == lim - 1){
            MyWorld M = (MyWorld) getWorld();
            Contenedor C = M.getContenedor();
            if(this.tipo.equals(C.getTipo())){
                M.perderPuntos();
            }
            getWorld().removeObject(this);
        }
    }
    
}
