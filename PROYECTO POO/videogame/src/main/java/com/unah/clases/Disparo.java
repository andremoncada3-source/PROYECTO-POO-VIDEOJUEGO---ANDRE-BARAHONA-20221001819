package com.unah.clases;

public class Disparo extends ObjetoJuego{

    public Disparo(int x, int y, String nombreImagen, int velocidad){
        super(x, y, nombreImagen, velocidad, 10, 20);
    }

    public void mover (){
        this.y -= velocidad;
    }
}