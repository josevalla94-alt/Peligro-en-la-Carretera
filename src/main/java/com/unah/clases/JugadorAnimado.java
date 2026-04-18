package com.unah.clases;

import java.util.HashMap;

import com.unah.App;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.shape.Rectangle;

public class JugadorAnimado {
    private int x;
    private int y;
    private String indiceImagen;
    private int velocidad;
    private HashMap<String, Animacion> animaciones;
    private String animacionActual;

    // Coordenadas del fragmento de imagen a pintar
    private int xImagen;
    private int yImagen;
    private int anchoImagen;
    private int altoImagen;

    // Nuevos atributos para el juego de carros
    private int vidas;
    private int anchoColision;
    private int altoColision;
    private int cooldownDisparo;
    private long ultimoDisparo;

    public JugadorAnimado(int x, int y, String indiceImagen, int velocidad, String animacionActual) {
        this.x = x;
        this.y = y;
        this.indiceImagen = indiceImagen;
        this.velocidad = velocidad;
        this.animacionActual = animacionActual;

        this.vidas = 3;
        this.anchoColision = 70;
        this.altoColision = 110;
        this.cooldownDisparo = 250; // milisegundos
        this.ultimoDisparo = 0;

        inicializarAnimaciones();
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public String getIndiceImagen() {
        return indiceImagen;
    }

    public void setIndiceImagen(String indiceImagen) {
        this.indiceImagen = indiceImagen;
    }

    public int getVidas() {
        return vidas;
    }

    public void setVidas(int vidas) {
        this.vidas = vidas;
    }

    public String getAnimacionActual() {
        return animacionActual;
    }

    public void setAnimacionActual(String animacionActual) {
        this.animacionActual = animacionActual;
    }

    public int getAnchoColision() {
        return anchoColision;
    }

    public int getAltoColision() {
        return altoColision;
    }

    public boolean estaVivo() {
        return this.vidas > 0;
    }

    public void recibirDanio(int cantidad) {
        this.vidas -= cantidad;
        if (this.vidas < 0) {
            this.vidas = 0;
        }
    }

    public void curar(int cantidad) {
        this.vidas += cantidad;
        if (this.vidas > 5) {
            this.vidas = 5;
        }
    }

    public boolean puedeDisparar() {
        long tiempoActual = System.currentTimeMillis();
        return (tiempoActual - ultimoDisparo) >= cooldownDisparo;
    }

    public void registrarDisparo() {
        this.ultimoDisparo = System.currentTimeMillis();
    }

	public Bala disparar() {
    if (!puedeDisparar()) {
        return null;
        }

    registrarDisparo();

    int xBala = this.x + (this.anchoColision / 2) - 4;
    int yBala = this.y - 10;

    return new Bala(xBala, yBala, 8, null);
    }

    // Obtener las coordenadas del fragmento de imagen a pintar
    public void actualizarAnimacion(double t) {
    if (this.indiceImagen.equals("carro_jugador")) {
        return;
    }

    Rectangle coordenadasActuales = this.animaciones.get(animacionActual).calcularFrame(t);
    this.xImagen = (int) coordenadasActuales.getX();
    this.yImagen = (int) coordenadasActuales.getY();
    this.anchoImagen = (int) coordenadasActuales.getWidth();
    this.altoImagen = (int) coordenadasActuales.getHeight();
      }

      
    public void mover() {
        if (App.derecha) {
            this.x += velocidad;
        }

        if (App.izquierda) {
            this.x -= velocidad;
        }

        if (App.arriba && this.y > 250) {
         this.y -= velocidad;
}

        if (App.abajo) {
            this.y += velocidad;
        }

        limitarMovimientoPantalla();
    }

    private void limitarMovimientoPantalla() {
        int anchoVentana = 1000;
        int altoVentana = 500;

        if (this.x < 0) {
            this.x = 0;
        }

        if (this.y < 0) {
            this.y = 0;
        }

        if (this.x + this.anchoColision > anchoVentana) {
            this.x = anchoVentana - this.anchoColision;
        }

        if (this.y + this.altoColision > altoVentana) {
            this.y = altoVentana - this.altoColision;
        }
    }

    public void pintar(GraphicsContext graficos) {

     if (this.indiceImagen.equals("carro_jugador")) {
        graficos.drawImage(
                App.imagenes.get(this.indiceImagen),
                this.x, this.y,
                80, 120
        );
     } else {
        graficos.drawImage(
                App.imagenes.get(this.indiceImagen),
                this.xImagen, this.yImagen,
                this.anchoImagen, this.altoImagen,
                this.x, this.y,
                this.anchoImagen, this.altoImagen
        );
    }
}


    public Rectangle obtenerRectangulo() {
    return new Rectangle(this.x + 15, this.y + 15, 40, 90);
    }

    public void inicializarAnimaciones() {
        animaciones = new HashMap<>();

        Rectangle coordenadasCorrer[] = {
            new Rectangle(13, 229, 75, 68),
            new Rectangle(100, 229, 75, 68),
            new Rectangle(171, 229, 75, 68),
            new Rectangle(230, 229, 75, 68),
            new Rectangle(287, 224, 75, 73),
            new Rectangle(423, 229, 75, 68),
            new Rectangle(500, 229, 75, 68),
            new Rectangle(576, 229, 75, 68),
            new Rectangle(640, 229, 75, 68),
            new Rectangle(699, 229, 75, 68),
            new Rectangle(764, 229, 75, 68),
            new Rectangle(836, 229, 75, 73),
            new Rectangle(907, 229, 75, 68)
        };

        Animacion animacionCorrer = new Animacion("correr", coordenadasCorrer, 0.05);
        animaciones.put("correr", animacionCorrer);

        Rectangle coordenadasDescanso[] = {
            new Rectangle(26, 16, 63, 73),
            new Rectangle(89, 16, 63, 73),
            new Rectangle(154, 16, 63, 73),
            new Rectangle(226, 16, 63, 73)
        };

        Animacion animacionDescanso = new Animacion("descanso", coordenadasDescanso, 0.2);
        animaciones.put("descanso", animacionDescanso);
    }

}