package com.unah.clases;

import com.unah.App;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.shape.Rectangle;

public class ObjetoJuego {
    protected int x;
    protected int y;
    protected String nombreImagen;
    protected int velocidad;
    protected int ancho;
    protected int alto;

    public ObjetoJuego (int x, int y, String nombreImagen, int velocidad, int ancho, int alto){
        this.x = x;
        this.y = y;
        this.nombreImagen = nombreImagen;
        this.velocidad = velocidad;
        this.ancho = ancho;
        this.alto = alto;
    } 
    public int getX (){
        return x;
    }  
    public void setX(int x){
        this.x = x;
    }

    public int getY(){
        return y;
    }
    public void setY(int y){
        this.y = y;
    }

    public void pintar (GraphicsContext graficos){
        graficos.drawImage(App.imagenes.get(nombreImagen), this.x, this.y, this.ancho, this.alto);
    }

    public Rectangle obtenerRectangulo(){
        return new Rectangle (this.x, this.y, this.ancho, this.alto);
    }
}