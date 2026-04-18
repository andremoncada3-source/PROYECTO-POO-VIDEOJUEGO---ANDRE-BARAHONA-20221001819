package com.unah.clases;

public class Tanque  extends Enemigo {
    public Tanque (int x, int y){
        super(x, y,  "tanque", 2, 5);

        this.ancho = 80;
        this.alto = 80;
    }
    @Override
    public javafx.scene.shape.Rectangle obtenerRectangulo(){
        return new javafx.scene.shape.Rectangle(this.x + 15, this.y + 15, this.ancho -30, this.alto -30);
    }
}