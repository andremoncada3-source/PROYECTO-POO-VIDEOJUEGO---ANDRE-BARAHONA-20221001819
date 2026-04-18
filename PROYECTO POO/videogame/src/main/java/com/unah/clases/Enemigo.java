package com.unah.clases;

public class Enemigo extends ObjetoJuego {
    private int vidas;
    
    public Enemigo (int x, int y, String nombreImagen, int velocidad, int vidas){
        super(x, y, nombreImagen, velocidad, 50, 50);
        this.vidas = vidas;
    }
    public int getVidas(){
        return vidas;
    }
    public void setvidas(int vidas){
        this.vidas = vidas;
    }
    public void recibirDano(){
        this.vidas--;
    } 
    public void mover(int jugadorX){
        this.y += velocidad;
        if (this.x < jugadorX) this.x += 1;
        if (this.x > jugadorX) this.x -= 1;
    }
}