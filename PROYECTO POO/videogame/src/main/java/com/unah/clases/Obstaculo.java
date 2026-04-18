package com.unah.clases;

public class Obstaculo extends ObjetoJuego {
    public Obstaculo (int x, int y){
        super(x, y, "meteorito", 2, 80, 80);
    }
    public void mover (){
        this.y += velocidad;
    }

    @Override
    public javafx.scene.shape.Rectangle obtenerRectangulo(){
        return new javafx.scene.shape.Rectangle(this.x + 5, this.y + 7, 70, 70);
    }
}