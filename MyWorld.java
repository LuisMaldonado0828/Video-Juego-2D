import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{
    private Jugador J = new Jugador("Luis");
    private Puntos P = new Puntos();
    private Vida V = new Vida();
    private Contenedor C  = new Contenedor();
    
    public MyWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 700, 1); 
        addObject(J,300,500);
        addObject(C,300,670);
        addObject(P,89,680);
        addObject(V,535,680);
        
    }
      public Jugador getJugador(){
        return this.J;
    }
    
    public void setJugador(Jugador jugador){
         this.J = jugador;
    }
    
    public Puntos getPuntos(){
        return this.P;
    }
    
    public void setPuntos(Puntos puntaje){
         this.P = puntaje;
    }
    
    public Contenedor getContenedor(){
        return this.C;
    }
    
    public void setContenedor(Contenedor contenedor){
        this.C = contenedor;
    }
    
    public Vida getVida(){
        return this.V;
    }
    
    public void setVida(Vida vida){
        this.V = vida;
    }
    
    public void sumarPuntos(){
        int actualPuntos = P.getCantidadPuntos();
        P.setCantidadPuntos(actualPuntos + 3);
    }
    
    public void perderPuntos(){
        int actualPuntos = P.getCantidadPuntos();
        P.setCantidadPuntos(actualPuntos - 1);
    }
    
    public void perderVida(){
        int actualVida = V.getNumeroVida();
        V.setNumeroVida(actualVida - 1);
    }
    
    
    public void act(){
        if(Greenfoot.getRandomNumber(100)<1){
             crearResiduoOrganico();
        }
        if(Greenfoot.getRandomNumber(200)<1){
             crearResiduoReciclable();
        }
        if(Greenfoot.getRandomNumber(300)<1){
             crearResiduoNoAprovechable();
        }
      
    }
    
    
    public void crearResiduoOrganico(){
        addObject(new ResiduoOrganico(), Greenfoot.getRandomNumber(600),0);
    }
    
    public void crearResiduoReciclable(){
        addObject(new ResiduoReciclable(), Greenfoot.getRandomNumber(600),0);
    }
    
    public void crearResiduoNoAprovechable(){
        addObject(new ResiduoNoAprovechable(), Greenfoot.getRandomNumber(600),0);
    }
    
   
}
