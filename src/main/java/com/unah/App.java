package com.unah;

import java.util.ArrayList;
import java.util.HashMap;

import com.unah.clases.Bala;
import com.unah.clases.Enemigo;
import com.unah.clases.Explosion;
import com.unah.clases.Item;
import com.unah.clases.JugadorAnimado;
import com.unah.clases.Tile;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import com.unah.clases.Obstaculo;
import com.unah.clases.ScoreManager;
import javafx.application.Platform;
import javafx.scene.control.TextInputDialog;
import javafx.scene.control.Alert;
import java.util.Optional;
import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class App extends Application{
	private Scene escena;
	private Group root;
	private Canvas canvas;
	private GraphicsContext graficos;
	private int puntuacion = 0;
	//private Jugador jugador;
	private JugadorAnimado jugadorAnimado;
	public static boolean derecha=false;
	public static boolean izquierda=false;
	public static boolean arriba=false;
	public static boolean abajo=false;
	public static boolean disparar=false;
	public static HashMap<String, Image> imagenes; //Shift+Ctrl+O
    private boolean juegoIniciado = false;
    private boolean juegoTerminado = false;
    private double tiempoInicioPartida = 0;
    private double tiempoActualJuego = 0;
	private int oleada = 0;
    private int velocidadScroll = 2;
    private int desplazamientoCarretera = 0;
    private int oleadaObstaculos = 0;
    private ScoreManager scoreManager;
    private boolean puntajeGuardado = false;
    private int oleadaItems = 0;
    private int monedas = 0;
    private final int LIMITE_IZQUIERDO_CARRETERA = 230;
    private final int LIMITE_DERECHO_CARRETERA = 700;
    private final int[] carriles = {260, 460, 660};
    private AudioClip sonidoExplosion;
    private MediaPlayer musicaFondo;


    //private ArrayList<Image> imagenes;
	private ArrayList<Tile> tiles;
	private ArrayList<Bala> balas;
	private ArrayList<Enemigo> enemigos;
    private ArrayList<Obstaculo> obstaculos;
	private ArrayList<Explosion> explosiones;
    private ArrayList<Item> items;
   
	
	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage ventana) throws Exception {
        inicializarComponentes();
		graficos = canvas.getGraphicsContext2D();
		root.getChildren().add(canvas);
		ventana.setScene(escena);
		ventana.setTitle("Peligro en la carretera By R. Valladares ");
		gestionarEventos();
		ventana.show();
        if (musicaFondo != null) {
        musicaFondo.play();
        }
        canvas.requestFocus();
        cicloJuego();
    }
	
	public void inicializarComponentes() {
		//jugador = new Jugador(-50,400,"goku",1);
		jugadorAnimado = new JugadorAnimado(450, 380, "carro_jugador", 4, "descanso");
		root = new Group();
		escena = new Scene(root,1000,500);
		canvas  = new Canvas(1000,500);
		imagenes = new HashMap<String,Image>();
		cargarImagenes();
		//cargarTiles();
		balas = new ArrayList<>();
		enemigos = new ArrayList<>();
		obstaculos = new ArrayList<>();
        explosiones = new ArrayList<>();
        items = new ArrayList<>();
        scoreManager = new ScoreManager("top10.txt");
        tiles = new ArrayList<>();
        tiles.add(new Tile(0, -700, "tile1"));
        tiles.add(new Tile(0, 0, "tile2"));
        tiles.add(new Tile(0, 700, "tile3"));
    } 
	
	public void cargarImagenes() {
		imagenes.put("carro_jugador", new Image(getClass().getResource("carro_jugador.png").toExternalForm()));
		imagenes.put("item", new Image(getClass().getResource("item.png").toExternalForm()));
        imagenes.put("barril", new Image(getClass().getResource("barril.png").toExternalForm()));
        imagenes.put("cono", new Image(getClass().getResource("cono.png").toExternalForm()));
        imagenes.put("carro_destruido", new Image(getClass().getResource("carro_destruido.png").toExternalForm()));
        imagenes.put("explosion", new Image(getClass().getResource("explosion.png").toExternalForm()));	
        imagenes.put("moneda", new Image(getClass().getResource("item.png").toExternalForm()));
        imagenes.put("vida_extra", new Image(getClass().getResource("vida_extra.png").toExternalForm()));
        imagenes.put("tile1", new Image(getClass().getResource("tile1.png").toExternalForm()));
        imagenes.put("tile2", new Image(getClass().getResource("tile2.png").toExternalForm()));
        imagenes.put("tile3", new Image(getClass().getResource("tile3.png").toExternalForm()));
        imagenes.put("enemigo_pickup", new Image(getClass().getResource("enemigo_pickup.png").toExternalForm()));
        sonidoExplosion = new AudioClip(getClass().getResource("explosion.mp3").toExternalForm());
        Media musica = new Media(getClass().getResource("musica_fondo.mp3").toExternalForm());
        musicaFondo = new MediaPlayer(musica);
        musicaFondo.setCycleCount(MediaPlayer.INDEFINITE);
        musicaFondo.setVolume(0.3); 
       }

	
	public void pintar() {

       // LIMPIAR pantalla
    
    // =========================
       if (!juegoIniciado) {

    graficos.setFill(Color.WHITE);
    graficos.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

    graficos.setFill(Color.RED);
    graficos.setFont(new Font("Verdana", 40));

    String texto = "             START\n     (Presione ENTER) ";

    // Ajustado manualmente al centro
    graficos.fillText(texto, 220, 250);

    return;
}
   
    // FONDO (TILEMAP)

    for (Tile t : tiles) {
        t.pintar(graficos);
    }
    

   
    // OBSTÁCULOS
    
    for (Obstaculo o : obstaculos) {
        o.pintar(graficos);
    }

    
    // ENEMIGOS
    
    for (Enemigo e : enemigos) {
        e.pintar(graficos);
    }

    // EXPLOSIONES
    
    for (Explosion ex : explosiones) {
        ex.pintar(graficos);
    }

    
    // JUGADOR
   
    jugadorAnimado.pintar(graficos);

    
    // ITEMS (monedas / vida)
    
    for (Item it : items) {
        it.pintar(graficos);
    }

    // BALAS
    
    for (Bala b : balas) {
        b.pintar(graficos);
    }

    
    // HUD (PUNTOS / VIDAS / MONEDAS)
    
        graficos.setFill(Color.rgb(0, 0, 0, 0.45));
        graficos.fillRoundRect(10, 10, 230, 110, 15, 15);

// Título pequeño
        graficos.setFill(Color.WHITE);
        graficos.setFont(Font.font("Impact", FontWeight.BOLD, 18));
        graficos.fillText("Peligro en la carretera", 25, 30);

// Puntos
        graficos.setFill(Color.GOLD);
        graficos.setFont(Font.font("Impact", FontWeight.BOLD, 22));
        graficos.fillText("PUNTOS: " + puntuacion, 25, 55);

// Vidas
        graficos.setFill(Color.RED);
        graficos.setFont(Font.font("Impact", FontWeight.BOLD, 22));
        graficos.fillText("VIDAS: " + jugadorAnimado.getVidas(), 25, 80);

// Monedas
        graficos.setFill(Color.LIMEGREEN);
        graficos.setFont(Font.font("Impact", FontWeight.BOLD, 22));
        graficos.fillText("MONEDAS: " + monedas, 25, 105);
    
        // GAME OVER
    
            if (!jugadorAnimado.estaVivo()) {
         graficos.setFill(Color.rgb(0, 0, 0, 0.55));
         graficos.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

        graficos.setFill(Color.RED);
        graficos.setFont(Font.font("Impact", FontWeight.BOLD, 55));
        graficos.fillText("      GAME OVER", 310, 230);

        graficos.setFill(Color.WHITE);
        graficos.setFont(Font.font("Verdana", FontWeight.BOLD, 22));
        graficos.fillText("  Presiona R para reiniciar", 330, 280);
        }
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
	                        disparar = true;
	                        break;
                        case "ENTER":
                        if (!juegoIniciado) {
                     juegoIniciado = true;
                     juegoTerminado = false;
                     tiempoInicioPartida = tiempoActualJuego;
                      }
                            break;

                         case "R":
                        if (juegoTerminado) {
                        reiniciarJuego();
                         }
                         break;    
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
	                disparar = false;
	                break;
			}
				
			}
			
		});
		
	}
	
	public void cicloJuego() {
		long tiempoInicial = System.nanoTime();
		AnimationTimer animationTimer = new AnimationTimer() {
			//Esta rutina simula un ciclo de 60FPS
			@Override
         public void handle(long tiempoActualNanoSegundos) {
         double t = (tiempoActualNanoSegundos - tiempoInicial) / 1000000000.0;
          actualizar(t);
          pintar();
         }
			
		};
		animationTimer.start(); //Inicia el ciclo
	}
	
    public void actualizar(double t) {
    tiempoActualJuego = t;

    if (!juegoIniciado) {
        return;
    }

    double tiempoPartida = t - tiempoInicioPartida;

    if (!jugadorAnimado.estaVivo()) {
    if (!puntajeGuardado) {
        puntajeGuardado = true;
        juegoTerminado = true;

        if (scoreManager.entraAlTop10(puntuacion)) {
            Platform.runLater(() -> {
                String nombre = pedirNombreTop10();
                scoreManager.agregarPuntaje(nombre, puntuacion);
                mostrarTop10();
            });
        }
    }

    return;
}

    jugadorAnimado.mover();
    jugadorAnimado.actualizarAnimacion(t);
      
     if (jugadorAnimado.getX() < LIMITE_IZQUIERDO_CARRETERA) {
    jugadorAnimado.setX(LIMITE_IZQUIERDO_CARRETERA);
     }

     if (jugadorAnimado.getX() > LIMITE_DERECHO_CARRETERA) {
    jugadorAnimado.setX(LIMITE_DERECHO_CARRETERA);
     }
       
    if (disparar) {
        Bala nuevaBala = jugadorAnimado.disparar();
        if (nuevaBala != null) {
            balas.add(nuevaBala);
        }
    }

    // Mover balas
    for (int i = 0; i < balas.size(); i++) {
        balas.get(i).mover();
    }

   
    // ENEMIGOS PLANIFICADOS
   
    if (oleada == 0 && tiempoPartida > 2) {
    enemigos.add(new Enemigo(carriles[0], 0, 1));
    oleada++;
    }

    if (oleada == 1 && tiempoPartida > 4) {
    enemigos.add(new Enemigo(carriles[2], 0, 2));
    oleada++;
    }

    if (oleada == 2 && tiempoPartida > 6) {
    enemigos.add(new Enemigo(carriles[1], 0, 3));
    oleada++;
    }

    if (oleada == 3 && tiempoPartida > 8) {
    enemigos.add(new Enemigo(carriles[0], 0, 1));
    enemigos.add(new Enemigo(carriles[2], 0, 1));
    oleada++;
     }

    if (oleada == 4 && tiempoPartida > 10) {
    enemigos.add(new Enemigo(carriles[0], 0, 2));
    enemigos.add(new Enemigo(carriles[1], 0, 3));
    oleada++;
     }

    if (oleada == 5 && tiempoPartida > 13) {
    enemigos.add(new Enemigo(carriles[0], 0, 1));
    enemigos.add(new Enemigo(carriles[1], 0, 2));
    enemigos.add(new Enemigo(carriles[2], 0, 3));
    oleada++;
    }

   
    // OBSTÁCULOS PLANIFICADOS

   if (oleadaObstaculos == 0 && tiempoPartida > 3) {
    obstaculos.add(new Obstaculo(carriles[0], 0, 1));
    oleadaObstaculos++;
    }

   if (oleadaObstaculos == 1 && tiempoPartida > 5) {
    obstaculos.add(new Obstaculo(carriles[1], 0, 2));
    oleadaObstaculos++;
    }

   if (oleadaObstaculos == 2 && tiempoPartida > 7) {
    obstaculos.add(new Obstaculo(carriles[2], 0, 3));
    oleadaObstaculos++;
  }

   if (oleadaObstaculos == 3 && tiempoPartida > 9) {
    obstaculos.add(new Obstaculo(carriles[0], 0, 1));
    obstaculos.add(new Obstaculo(carriles[2], 0, 2));
    oleadaObstaculos++;
    }
   
    // ITEMS 
    if (oleadaItems == 0 && tiempoPartida > 4) {
    items.add(new Item(carriles[1], 0, 1)); // moneda
    oleadaItems++;
    }

   if (oleadaItems == 1 && tiempoPartida > 8) {
    items.add(new Item(carriles[0], 0, 1));
    oleadaItems++;
   }

    if (oleadaItems == 2 && tiempoPartida > 12) {
    items.add(new Item(carriles[2], 0, 2)); // vida extra
    oleadaItems++;
    }
    
    // MOVER OBJETOS
    
    for (int i = 0; i < enemigos.size(); i++) {
        enemigos.get(i).mover(jugadorAnimado);
    }

    for (int i = 0; i < obstaculos.size(); i++) {
        obstaculos.get(i).mover();
    }

    for (int i = 0; i < items.size(); i++) {
        items.get(i).mover();
    }

    for (int i = 0; i < explosiones.size(); i++) {
        explosiones.get(i).actualizar();
    }

   
    // SCROLL GLOBAL
   
    for (int i = 0; i < enemigos.size(); i++) {
        enemigos.get(i).setY(enemigos.get(i).getY() + velocidadScroll);
    }

    for (int i = 0; i < obstaculos.size(); i++) {
        obstaculos.get(i).setY(obstaculos.get(i).getY() + velocidadScroll);
    }

    for (int i = 0; i < items.size(); i++) {
        items.get(i).setY(items.get(i).getY() + velocidadScroll);
    }

   
    // COLISIÓN BALA - ENEMIGO
  
    for (int i = 0; i < balas.size(); i++) {
        for (int j = 0; j < enemigos.size(); j++) {
            if (enemigos.get(j).isActivo() &&
                balas.get(i).obtenerRectangulo().intersects(
                    enemigos.get(j).obtenerRectangulo().getBoundsInLocal())) {

                balas.get(i).setActiva(false);
                enemigos.get(j).recibirDanio();

                if (!enemigos.get(j).isActivo()) {
                explosiones.add(new Explosion(
                enemigos.get(j).getX(),
                enemigos.get(j).getY()
                ));

                if (sonidoExplosion != null) {
                sonidoExplosion.play();
           }

             puntuacion += 10;
        }
                break;
            }
        }
    }

    // COLISIÓN ENEMIGO - JUGADOR
   
    for (int i = 0; i < enemigos.size(); i++) {
        if (enemigos.get(i).isActivo() &&
            enemigos.get(i).obtenerRectangulo().intersects(
                jugadorAnimado.obtenerRectangulo().getBoundsInLocal())) {

            enemigos.get(i).setActivo(false);
            jugadorAnimado.recibirDanio(1);
        }
    }

    
    // COLISIÓN OBSTÁCULO - JUGADOR
 
    for (int i = 0; i < obstaculos.size(); i++) {
        if (obstaculos.get(i).isActivo() &&
            obstaculos.get(i).obtenerRectangulo().intersects(
                jugadorAnimado.obtenerRectangulo().getBoundsInLocal())) {

            obstaculos.get(i).setActivo(false);
            jugadorAnimado.recibirDanio(1);
        }
    }

    // COLISIÓN ITEM - JUGADOR
  
    for (int i = 0; i < items.size(); i++) {
        if (items.get(i).isActivo() &&
            items.get(i).obtenerRectangulo().intersects(
                jugadorAnimado.obtenerRectangulo().getBoundsInLocal())) {

            if (items.get(i).getTipo() == 1) {
                monedas++;
                puntuacion += 5;
            } else if (items.get(i).getTipo() == 2) {
                int vidasActuales = jugadorAnimado.getVidas();

                if (vidasActuales < 5) {
                    jugadorAnimado.setVidas(vidasActuales + 1);
                } else {
                    puntuacion += 10;
                }
            }

            items.get(i).setActivo(false);
        }
    }

    // ELIMINAR INACTIVOS
    
    for (int i = balas.size() - 1; i >= 0; i--) {
        if (!balas.get(i).isActiva()) {
            balas.remove(i);
        }
    }

    for (int i = enemigos.size() - 1; i >= 0; i--) {
        if (!enemigos.get(i).isActivo()) {
            enemigos.remove(i);
        }
    }

    for (int i = obstaculos.size() - 1; i >= 0; i--) {
        if (!obstaculos.get(i).isActivo()) {
            obstaculos.remove(i);
        }
    }

    for (int i = explosiones.size() - 1; i >= 0; i--) {
        if (!explosiones.get(i).isActiva()) {
            explosiones.remove(i);
        }
    }

    for (int i = items.size() - 1; i >= 0; i--) {
        if (!items.get(i).isActivo()) {
            items.remove(i);
        }
    }

    // REINICIAR OLEADAS
   
    if (enemigos.isEmpty() && tiempoPartida > 15) {
        oleada = 0;
    }

    if (obstaculos.isEmpty() && tiempoPartida > 15) {
        oleadaObstaculos = 0;
    }

    if (items.isEmpty() && tiempoPartida > 18) {
        oleadaItems = 0;
    }

    
    // SCROLL DE TILES Y CARRETERA
    
    for (int i = 0; i < tiles.size(); i++) {
        tiles.get(i).setY(tiles.get(i).getY() + velocidadScroll);
    }

    desplazamientoCarretera += velocidadScroll;

    if (desplazamientoCarretera >= 90) {
        desplazamientoCarretera = 0;
    }

    for (int i = 0; i < tiles.size(); i++) {
        if (tiles.get(i).getY() >= 700) {
            tiles.get(i).setY(tiles.get(i).getY() - 700 * 3 );
        }
    }
}
  public void reiniciarJuego() {
    puntuacion = 0;
    monedas = 0;
    puntajeGuardado = false;
    oleada = 0;
    oleadaObstaculos = 0;
    oleadaItems = 0;
    desplazamientoCarretera = 0;

    juegoTerminado = false;
    juegoIniciado = true;
    tiempoInicioPartida = tiempoActualJuego;

    balas.clear();
    enemigos.clear();
    obstaculos.clear();
    explosiones.clear();
    items.clear();

    jugadorAnimado = new JugadorAnimado(450, 380, "carro_jugador", 4, "descanso");
  }
  
  public String pedirNombreTop10() {
    TextInputDialog dialogo = new TextInputDialog();
    dialogo.setTitle("Nuevo Puntaje");
    dialogo.setHeaderText("¡Entraste al Top 10!");
    dialogo.setContentText("Ingresa tu nombre:");

    Optional<String> resultado = dialogo.showAndWait();

    if (resultado.isPresent()) {
        String nombre = resultado.get().trim();
        if (!nombre.isEmpty()) {
            return nombre;
        }
    }

    return "Jugador";
}


 public void mostrarTop10() {
    Alert alerta = new Alert(Alert.AlertType.INFORMATION);
    alerta.setTitle("Top 10");
    alerta.setHeaderText("Mejores puntuaciones");
    alerta.setContentText(scoreManager.obtenerTop10ComoTexto());
    alerta.showAndWait();
 }

}