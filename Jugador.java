import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Jugador here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Jugador extends Actor
{
    private String nombre,estado;
    private int vida,velocidad;
    private Residuo residuoTransportado;
    
    public Jugador(String nombre){
        this.nombre = nombre;
        this.vida = 3;
        this.estado = "Libre";
        this.velocidad = 8;
    }
    
    public String getNombre(){
        return this.nombre;
    }
    
    public void setNombre(String nuevoNombre){
        this.nombre = nuevoNombre;
    }
    
    public int getVida(){
        return this.vida;
    }
    
    public void setVida(int cantidadVidas){
        this.vida =  cantidadVidas;
    }
    
     public int getVelocidad(){
        return this.velocidad;
    }
    
    public void setVelocidad(int nuevaVelocidad){
        this.velocidad =  nuevaVelocidad;
    }
    
    public String getEstado(){
        return this.estado;
    }
    
    public void setEstado (String nuevoEstado){
        this.estado = nuevoEstado;
    }
    
    public Residuo getResiduoTransportado(){
        return this.residuoTransportado;
    }
    
    public void setResiduoTransportado(Residuo nuevoResiduo){
        this.residuoTransportado = nuevoResiduo;
    }
    
    public void act()
    {
        mover();
        llevarResiduo();
        entregarResiduo();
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
        if(Greenfoot.isKeyDown("w")){
            if(lim <= y - velocidad){
                y -= velocidad;
            }
            
        }
        if(Greenfoot.isKeyDown("s")){
            if(getWorld().getHeight() - lim >= y + velocidad){
                y += velocidad;
            }
        }
        setLocation(x,y);
    }
    
    public void llevarResiduo(){
        Residuo R = (Residuo) getOneIntersectingObject(Residuo.class);//(Class<?>) : Actor ->  Se utiliza para saber si esta tocando a otro objeto en este caso  de tipo Residuo
        if(R != null){
            if(estado.equalsIgnoreCase("Libre")){
                setResiduoTransportado(R);
                getWorld().removeObject(R);
                setEstado("Llevando");
            
            }
        }
        
    }
    
    public void entregarResiduo(){
        Actor C = getOneIntersectingObject(Contenedor.class);
        if(C != null){
            if(estado.equalsIgnoreCase("Llevando")){
                getWorld().addObject(getResiduoTransportado(), getX(), getY());
                setEstado("Libre");
            }
        }
    }
 
}
