package com.unah.clases;

import com.unah.App;

public class NaveJugador extends ObjetoJuego {
    private int vidas;
    
    public NaveJugador(int x, int y, String nombreImagen, int velocidad, int vidas){
        super(x, y, nombreImagen, velocidad, 70, 70);
        this.vidas = vidas;
    }

    public int getVidas(){
        return vidas;
    }
    public void setVidas(int vidas){
        this.vidas = vidas;
    }
    public void recibirDano(){
        this.vidas--;
    }
    
    public void mover(){
        if (App.arriba){
            this.y -= velocidad;
        }
        if (App.abajo){
            this.y += velocidad;
        }
        if (App.izquierda){
            this.x -= velocidad;
        }
        if(App.derecha){
            this.x += velocidad;
        }
        if (this.x < 0){
            this.x = 0;
        }
        if (this.x > 1000 - this.ancho){
            this.x = 1000 - this.ancho;
        }
        if(this.y < 0) {
            this.y = 0;
        }
        if(this.y > 500 - this.alto){
            this.y = 500 - this.alto;
        }
    }
    @Override
    public javafx.scene.shape.Rectangle obtenerRectangulo(){
        return new javafx.scene.shape.Rectangle(this.x + 25, this.y + 25, this.ancho -50, this.alto -50);
    }
}