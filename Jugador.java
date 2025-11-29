import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Jugador here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Jugador extends Actor
{
    private String nombre;
    private int velocidad;
    
    
    public Jugador(String nombre){
        this.nombre = nombre;
        this.velocidad = 8;
    }
    
    public String getNombre(){
        return this.nombre;
    }
    
    public void setNombre(String nuevoNombre){
        this.nombre = nuevoNombre;
    }
    
     public int getVelocidad(){
        return this.velocidad;
    }
    
    public void setVelocidad(int nuevaVelocidad){
        this.velocidad =  nuevaVelocidad;
    }
    
    public void act()
    {
        mover();
        atraparResiduo();
    }
    
    public void mover(){
        int x,y,lim;
        x = getX();
        y = getY();
        lim = 20;
        if(Greenfoot.isKeyDown("d")){
            if(getWorld().getWidth() - lim >= x + velocidad){
                x += velocidad;
            }
        }
        if(Greenfoot.isKeyDown("a")){
            if(lim <= x - velocidad){
                x -= velocidad;
            }
        }
        setLocation(x,y);
    }
    
    public void atraparResiduo(){
        Residuo R = (Residuo) getOneIntersectingObject(Residuo.class);
        if(R != null){
            MyWorld M = (MyWorld) getWorld();
            Contenedor C = M.getContenedor();
             if(C.getTipo().equalsIgnoreCase(R.getTipo())){
                 M.sumarPuntos();
            }else{
                M.perderVida();
            }
            getWorld().removeObject(R);
        }
        
    }
    
    
 
}
