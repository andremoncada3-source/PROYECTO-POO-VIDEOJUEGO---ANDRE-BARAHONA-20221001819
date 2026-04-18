package com.unah.clases;

public class Caza extends Enemigo {

    public Caza (int x, int y){
        super(x, y, "caza", 6,1);
    }

    @Override
    public void mover(int jugador){
        this.y += velocidad;
    }
}