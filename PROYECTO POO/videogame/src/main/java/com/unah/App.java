package com.unah;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Optional;
import java.util.Scanner;

import com.unah.clases.Caza;
import com.unah.clases.Disparo;
import com.unah.clases.Item;
import com.unah.clases.NaveJugador;
import com.unah.clases.Obstaculo;
import com.unah.clases.Tile;
import com.unah.clases.Enemigo;
import com.unah.clases.Tanque;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.TextInputDialog;
import javafx.scene.image.Image;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class App extends Application{
	private Scene escena;
	private Group root;
	private Canvas canvas;
	private GraphicsContext graficos;
	private int puntuacion = 0;
	//private Jugador jugador;
	private NaveJugador miNave;
	private ArrayList<Disparo> misDisparos;
	private ArrayList<Enemigo> misEnemigos;
	private ArrayList<Obstaculo> misObstaculos = new ArrayList<>();
	private ArrayList<Item> misItems = new ArrayList<>();
	private ArrayList<String> nombresTop = new ArrayList<>();
	private ArrayList<Integer> puntosTop = new ArrayList<>();
	private boolean juegoTerminado = false;
	private int contadorFrames = 0;
	private int contadorOleadas = 0;
	private AnimationTimer animationTimer;

	public static boolean derecha=false;
	public static boolean izquierda=false;
	public static boolean arriba=false;
	public static boolean abajo=false;
	public static HashMap<String, Image> imagenes; //Shift+Ctrl+O
	//private Item item;
	//private Item item2;
	//private ArrayList<Image> imagenes;
	
	private ArrayList<Tile> tiles;
	private int[][] mapa = {
			{1, 0, 0, 1, 0, 0, 0, 1, 0, 1},
			{0, 0, 1, 0, 0, 1, 0, 0, 1, 0},
			{0, 1, 0, 0, 0, 0, 0, 0, 0, 1},
			{0, 0, 0, 1, 1, 1, 1, 0, 0, 0},
			{1, 0, 0, 0, 0, 0, 0, 0, 0, 1},
			{0, 1, 0, 0, 1, 1, 0, 0, 1, 0},
			{0, 0, 1, 0, 0, 0, 0, 1, 0, 0},
			{1, 0, 0, 0, 0, 1, 0, 0, 0, 1},
			{0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
			{0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
	};
	
	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage ventana) throws Exception {
		inicializarComponentes();
		cargarPuntuaciones();
		graficos = canvas.getGraphicsContext2D();
		root.getChildren().add(canvas);
		escena.setFill(Color.BLACK);
		ventana.setScene(escena);
		ventana.setTitle("Star Fox");
		gestionarEventos();
		ventana.show();
        cargarMapa();       
        cicloJuego();
	}
	
	public void inicializarComponentes() {
		//jugador = new Jugador(-50,400,"goku",1);
		miNave = new NaveJugador(475, 400, "arwing", 5, 3);
		misDisparos = new ArrayList<Disparo>();
		misEnemigos = new ArrayList<Enemigo>();

		root = new Group();
		escena = new Scene(root,1000,500);
		canvas  = new Canvas(1000,500);
		imagenes = new HashMap<>();
		//item = new Item(100,200,0,0,"item");
		//item2 = new Item(200,200,0,0,"item");
		cargarImagenes();
		cargarTiles();
	}
	
	public void cargarImagenes() {
		imagenes.put("arwing", new Image(getClass().getResource("arwing.png").toExternalForm()));
		imagenes.put("enemigo_basico", new Image(getClass().getResource("enemigo_basico.png").toExternalForm()));
		imagenes.put("tile_espacio", new Image(getClass().getResource("espacio.png").toExternalForm()));
		imagenes.put("disparo", new Image(getClass().getResource("disparo.png").toExternalForm()));
		imagenes.put("caza", new Image(getClass().getResource("caza.png").toExternalForm()));
		imagenes.put("tanque", new Image(getClass().getResource("tanque.png").toExternalForm()));
		imagenes.put("meteorito", new Image(getClass().getResource("meteorito.png").toExternalForm()));
		imagenes.put("item_vida", new Image(getClass().getResource("vida.png").toExternalForm()));
		imagenes.put("item_puntos", new Image(getClass().getResource("puntos.png").toExternalForm()));
		//imagenes.put("item", new Image(getClass().getResource("item.png").toExternalForm()));
	}

	public void pintar() {
		graficos.setFill(Color.BLACK);
		graficos.fillRect(0, 0, 1000, 500);
		//jugador.pintar(graficos);
		//Pintar tiles
		for (int i = 0; i<tiles.size(); i++){
			tiles.get(i).pintar(graficos);
		}

		miNave.pintar(graficos);
		
		for (int i = 0; i< misDisparos.size(); i++){
			misDisparos.get(i).pintar(graficos);
		}
		for (int i = 0; i < misEnemigos.size(); i++){
			misEnemigos.get(i).pintar(graficos);
		}
		for (int i = 0; i < misObstaculos.size(); i++){
			misObstaculos.get(i).pintar(graficos);
		}
		for (int i = 0; i < misItems.size(); i++){
			misItems.get(i).pintar(graficos);
		}
		graficos.setFill(Color.WHITE);
		graficos.setFont(new javafx.scene.text.Font("Arial", 20));
		graficos.fillText("Puntuacion: " + puntuacion, 20, 30);

		graficos.fillText("Vidas: ", 800, 30);
			for (int i = 0; i < miNave.getVidas(); i++){
				graficos.drawImage(imagenes.get("arwing"), 860 + (i * 40), 10, 30, 30);
			}
		//item.pintar(graficos);
		//item2.pintar(graficos);
	}

	public void cargarTiles() {
		tiles = new ArrayList<Tile>();
		int columnas = 15;
		int filas = 10;
		for (int i = 0; i < columnas; i++){
			for(int j = -1; j < filas; j++){
				tiles.add(new Tile(1, i * 70, j * 70, "tile_espacio", 0));
			}
		}
		//for(int i=0; i<mapa.length; i++) {
		//	for(int j=0; j<mapa[i].length; j++) {
		//		if (mapa[i][j]!=0)
		//			tiles.add(new Tile(mapa[i][j], i*70, j*70, "tilemap",0));
		//}
	}
	
	public void gestionarEventos() {
		//Evento cuando se presiona una tecla
		escena.setOnKeyPressed(new EventHandler<KeyEvent>() {
			@Override
			public void handle(KeyEvent evento) {
					//Aqui tengo que poner el codigo para identificar cuando se presiono una tecla
					switch (evento.getCode().toString()) {
						case "RIGHT": //derecha
							derecha=true;
							break;
						case "LEFT": //derecha
							izquierda=true;
						break;
						case "UP":
							arriba=true;
							break;
						case "DOWN":
							abajo=true;
							break;
						case "SPACE":
							//int ajusteX = miNave.getX() + 20;
							misDisparos.add(new Disparo(miNave.getX() + 30, miNave.getY(), "disparo",10));
							break;
						case "ENTER":
							if (juegoTerminado){
								reiniciarJuego();
							}
							break;	
						case "ESCAPE":
							System.exit(0);
							break;	
							//jugador.setVelocidad(10);
							//jugador.setIndiceImagen("goku-furioso");
							//break;
					}
			}			
		});
		
		escena.setOnKeyReleased(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent evento) {
				//Aqui tengo que poner el codigo para identificar cuando se soltó una tecla
				switch (evento.getCode().toString()) {
				case "RIGHT": //derecha
					derecha=false;
					break;
				case "LEFT": //derecha
					izquierda=false;
				break;
				case "UP":
					arriba=false;
					break;
				case "DOWN":
					abajo=false;
					break;
				case "SPACE":
					//jugador.setVelocidad(1);
					//jugador.setIndiceImagen("goku");
					break;
			    }	
			}
		});
	}
	
	public void cicloJuego() {
		long tiempoInicial = System.nanoTime();
		animationTimer = new AnimationTimer() {
			//Esta rutina simula un ciclo de 60FPS
			@Override
			public void handle(long tiempoActualNanoSegundos) {
				double t = (tiempoActualNanoSegundos - tiempoInicial) / 1000000000.0;

				if (!juegoTerminado){
					pintar();
					actualizar(t);
				} else {
					animationTimer.stop();
					evaluarPuntuacion();
				}	
			}	
		};
		animationTimer.start(); //Inicia el ciclo
	}
	
	///////
	public void actualizar(double t) {
		miNave.mover();

     //DISPAROS     
		for (int i = misDisparos.size() - 1; i >= 0; i--) {
			misDisparos.get(i).mover();
			if (misDisparos.get(i).getY() < 0){
				misDisparos.remove(i);
			}
		}

	 //FONDOS	
		for (int i = 0; i < tiles.size(); i++){
			int velocidadFondo = 1;
			tiles.get(i).setY(tiles.get(i).getY() + velocidadFondo);
			if (tiles.get(i).getY() >= 500){
				tiles.get(i).setY(-70);
			}
		}

     //APARICION DE ENEMIGOS (SPAWN)
	   contadorFrames++;
	   if (contadorFrames % 60 == 0){
		contadorOleadas++;
		int patron = contadorOleadas % 3;

		int xPlanificado = 0;
		if (patron == 0) xPlanificado = 150;
		if (patron == 1) xPlanificado = 450;
		if (patron == 2) xPlanificado = 740;

		if (contadorFrames % 300 == 0){
			misEnemigos.add (new Tanque(xPlanificado, -80));
		}
		else if (contadorFrames % 240 == 0){
			misEnemigos.add(new Caza(xPlanificado, -50));
		}
		else{
		    misEnemigos.add(new Enemigo(xPlanificado, -50, "enemigo_basico", 3, 1));
	   }

	   if (contadorFrames % 600 == 0){
		int xAleatorio = (int)(Math.random() * 800) + 100;

		if (Math.random() < 0.3){
			misItems.add(new Item(xAleatorio, -50, "VIDA"));
		} else {
			misItems.add(new Item(xAleatorio, -50, "PUNTOS"));
		}
	   }
	}
	  //APARICION DE ITEMS
	  if (contadorFrames % 600 == 0){
		int xAleatorio = (int)(Math.random() * 800) + 100;
		if (Math.random() < 0.3){
			misItems.add(new Item(xAleatorio, -50, "VIDA"));
		} else{
			misItems.add(new Item(xAleatorio, -50, "PUNTOS"));
		}
	  }
	   
     //MOVIMIENTO ENEMIGOS
		for (int i = misEnemigos.size()-1; i>= 0; i--){
			misEnemigos.get(i).mover(miNave.getX());
			if (misEnemigos.get(i).getY() > 500){
				misEnemigos.remove(i);
			}
		}

	 //MOVIMIENTO OBSTACULOS	
		for (int i = misObstaculos.size() - 1; i>= 0; i--){
			misObstaculos.get(i).mover();

			if (misObstaculos.get(i).getY() > 600){
				misObstaculos.remove(i);
			}
		}

		if (misObstaculos.isEmpty()){
			cargarMapa();
		}
	
	 //COLISIONES DISPAROS
		for (int i = misDisparos.size() - 1; i >= 0; i--){
			boolean balaDestruida = false;
			Rectangle rBala = misDisparos.get(i).obtenerRectangulo();

			for (int j = misEnemigos.size() - 1; j >= 0; j--){
				Rectangle rEnemigo = misEnemigos.get(j).obtenerRectangulo();

			    if (rBala.getX() < rEnemigo.getX() + rEnemigo.getWidth() &&
			        rBala.getX() + rBala.getWidth() > rEnemigo.getX() &&
			        rBala.getY() < rEnemigo.getY() + rEnemigo.getHeight() &&
			        rBala.getY() + rBala.getHeight() > rEnemigo.getY()) {

			        misEnemigos.get(j).recibirDano();
					balaDestruida = true;

					if (misEnemigos.get(j).getVidas()<= 0){
						if(misEnemigos.get(j) instanceof Tanque){
							puntuacion += 300;
						}
						else if (misEnemigos.get(j) instanceof Caza){
							puntuacion += 200;
						}
						else{
							puntuacion += 100;
						}
						misEnemigos.remove(j);
					}
					break;
				}	
		    }
			
			if (!balaDestruida){
				for(int k = misObstaculos.size() - 1; k>= 0; k--){
					Rectangle rRoca = misObstaculos.get(k).obtenerRectangulo();
					if (rBala.getX() < rRoca.getX() + rRoca.getWidth() &&
					    rBala.getX() + rBala.getWidth() > rRoca.getX() &&
					    rBala.getY() < rRoca.getY() + rRoca.getHeight() &&
					    rBala.getY() + rBala.getHeight() > rRoca.getY()){

						balaDestruida = true;
						break;
					}
				
				}
			}

	         if (balaDestruida){
		         misDisparos.remove(i);
		    }
	    }

	 //COLISIONES NAVE USANDO MATH
	    Rectangle rNave = miNave.obtenerRectangulo();
		
		for (int i = misEnemigos.size() - 1; i >= 0; i--){
			Rectangle rEnemigo = misEnemigos.get(i).obtenerRectangulo();

			if(rNave.getX() < rEnemigo.getX() + rEnemigo.getWidth() &&
			   rNave.getX() + rNave.getWidth() > rEnemigo.getX() &&
			   rNave.getY() < rEnemigo.getY() + rEnemigo.getHeight() &&
			   rNave.getY() + rNave.getHeight() > rEnemigo.getY()){

				misEnemigos.remove(i);
				miNave.recibirDano();
				System.out.println("¡Impacto Enemigo! Vidas Restantes; " + miNave.getVidas());

				if (miNave.getVidas() <= 0){
					juegoTerminado = true;
				}
		    }	
		}
		
		// jugadorAnimado.actualizarAnimacion(t);
		// jugadorAnimado.verificarColisiones(item);
		// jugadorAnimado.verificarColisiones(item2);

		for (int i = misObstaculos.size() - 1; i >= 0; i--){
			Rectangle rRoca = misObstaculos.get(i).obtenerRectangulo();

			if (rNave.getX() < rRoca.getX() + rRoca.getWidth() &&
			    rNave.getX() + rNave.getWidth() > rRoca.getX() &&
				rNave.getY() < rRoca.getY() + rRoca.getHeight() &&
				rNave.getY() + rNave.getHeight() > rRoca.getY()) {

					misObstaculos.remove(i);
					miNave.recibirDano();
					System.out.println("¡Choque con Asteroide! Vidas Restantes: " + miNave.getVidas());

					if (miNave.getVidas() <= 0){
						juegoTerminado = true;
					}
				}
			}

		for (int i = misItems.size() - 1; i >= 0; i--){
			misItems.get(i).mover();

			if (misItems.get(i).getY() > 500){
				misItems.remove(i);
			    continue;
		}

		Rectangle rItem = misItems.get(i).obtenerRectangulo();
		if (rNave.getX() < rItem.getX() + rItem.getWidth() &&
		    rNave.getX() + rNave.getWidth() > rItem.getX() &&
			rNave.getY() < rItem.getY() + rItem.getHeight() &&
			rNave.getY() + rNave.getHeight() > rItem.getY()){
			
				if (misItems.get(i).getTipo().equals ("VIDA")){
					if (miNave.getVidas() < 3) {
						miNave.setVidas(miNave.getVidas() + 1);
						System.out.println("¡Vida Recogida! Total: " + miNave.getVidas());
					}
				} else {
					puntuacion += 500;
					System.out.println("¡Bonus de Puntos! +500");
				}
				misItems.remove(i);
			}
		}
	}	
			
		public void cargarMapa(){
			for(int fila = 0; fila < mapa.length; fila++){
				for (int col = 0; col < mapa[fila].length; col++){
					if (mapa[fila][col] > 0){
						int x = col * 100;
						int y = -300 - (fila * 300);
						misObstaculos.add(new Obstaculo(x, y));
					}
				}
			}
		}
	 public void reiniciarJuego(){
		if (animationTimer != null){
			animationTimer.stop();
		}
		arriba = false;
		abajo = false;
		izquierda = false;
		derecha = false;

		puntuacion = 0;
		contadorFrames = 0;
		juegoTerminado = false;
		miNave = new NaveJugador (475, 400,"arwing", 5, 3);
		misDisparos.clear();
		misEnemigos.clear();
		misObstaculos.clear();
		misItems.clear();
		cicloJuego();
	 }

	 public void cargarPuntuaciones(){
		nombresTop.clear();
		puntosTop.clear();
		try {
			File archivo = new File("puntuaciones.txt");
			if (archivo.exists()){
				Scanner lector = new Scanner(archivo);
				while (lector.hasNextLine()){
					String linea = lector.nextLine();
					String[] partes = linea.split(",");
					if (partes.length == 2){
						nombresTop.add(partes[0]);
						puntosTop.add(Integer.parseInt(partes[1]));
					}
				}
				lector.close();
			}
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
	}

	public void guardarTop10(){
		try {
			FileWriter escritor = new FileWriter("puntuaciones.txt");
			for (int i = 0; i < puntosTop.size(); i++){
				escritor.write (nombresTop.get(i) + "," + puntosTop.get(i) + "\n");
			}
			escritor.close();
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
	}
	
     public void evaluarPuntuacion() {
        boolean top = false;

        if (puntosTop.size() < 10) {
            top = true;
        } else {
            for (int p : puntosTop) {
                if (puntuacion > p) {
                    top = true;
                    break;
                }
            }
        }

        //SI EL PUNTAJE ESTA EN TOP 10
        if (top) {
            javafx.application.Platform.runLater(() -> {
                TextInputDialog dialogo = new TextInputDialog("Piloto");
                dialogo.setTitle("Registro de Récord");
                dialogo.setHeaderText("¡Entraste al Top 10!");
                dialogo.setContentText("Ingresa tu nombre:");

                Optional<String> resultado = dialogo.showAndWait();
                String nombre = (resultado.isPresent() && !resultado.get().trim().isEmpty()) 
                                ? resultado.get() : "Anónimo";

                nombresTop.add(nombre);
                puntosTop.add(puntuacion);

                //ORDENAMIENTO BURBUJA
                for (int i = 0; i < puntosTop.size() - 1; i++) {
                    for (int j = 0; j < puntosTop.size() - i - 1; j++) {
                        if (puntosTop.get(j) < puntosTop.get(j + 1)) {
                            int tempP = puntosTop.get(j);
                            puntosTop.set(j, puntosTop.get(j + 1));
                            puntosTop.set(j + 1, tempP);
                            
                            String tempN = nombresTop.get(j);
                            nombresTop.set(j, nombresTop.get(j + 1));
                            nombresTop.set(j + 1, tempN);
                        }
                    }
                }

                if (puntosTop.size() > 10) {
                    puntosTop.remove(10);
                    nombresTop.remove(10);
                }

                guardarTop10(); 
                pintarGameOver(); 
            });
            
        } else {
            
            pintarGameOver();
        }
    }

 //GAMEOVER
	 public void pintarGameOver(){
        graficos.setFill(Color.rgb(0, 0, 0, 0.8)); 
        graficos.fillRect(0, 0, 1000, 500);
        
        //TEXTO GAME OVER Y PUNTOS
        graficos.setFill(Color.RED);
        graficos.setFont(new javafx.scene.text.Font("Arial", 50));
        graficos.fillText("GAME OVER", 350, 70);
        
        graficos.setFill(Color.WHITE);
        graficos.setFont(new javafx.scene.text.Font("Arial", 25));
        graficos.fillText("Tu Puntuación: " + puntuacion, 380, 110);

        // --- DIBUJAR EL TOP 10 VISUALMENTE ---
        graficos.setFill(Color.YELLOW);
        graficos.setFont(new javafx.scene.text.Font("Arial", 25));
        graficos.fillText("--- MEJORES PUNTAJES (TOP 10) ---", 270, 160);

        graficos.setFill(Color.WHITE);
        graficos.setFont(new javafx.scene.text.Font("Arial", 20));
       
        int posicionY = 200; 
        for (int i = 0; i < nombresTop.size(); i++) {
            graficos.fillText((i + 1) + ". " + nombresTop.get(i), 350, posicionY);
            graficos.fillText(String.valueOf(puntosTop.get(i)) + "", 600, posicionY);  
            posicionY += 25; 
        }

        //REINICIAR
        graficos.setFill(Color.LIGHTGRAY);
        graficos.setFont(new javafx.scene.text.Font("Arial", 18));
        graficos.fillText("Presiona ENTER para volver a intentar", 340, 450);
		
		graficos.setFill(Color.DARKGRAY);
		graficos.fillText("Presiona ESC para salir", 400, 480);
    }
}
 
