package com.unah.clases;

public class Item extends ObjetoJuego {
	private String tipo;

	public Item (int x, int y, String tipo){
		super(x, y, (tipo.equals("VIDA") ? "item_vida" : "item_puntos"), 2, 40, 40);
		this.tipo = tipo;
	}
	public String getTipo(){
		return tipo;
	}
	public void setTipo(String tipo){
		this.tipo = tipo;
	}
	public void mover(){
		this.y += velocidad;
	}
}