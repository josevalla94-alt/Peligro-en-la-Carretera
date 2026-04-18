package com.unah.clases;

import com.unah.App;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.shape.Rectangle;

public class Enemigo {

    private int x;
    private int y;
    private int tipo;
    private int velocidad;
    private int ancho;
    private int alto;
    private boolean activo = true;
    private int vida = 1;

    public Enemigo(int x, int y, int tipo) {
        this.x = x;
        this.y = y;
        this.tipo = tipo;

        switch (tipo) {
            case 1:
                velocidad = 2;
                ancho = 80;
                alto = 120;
                vida = 1;
                break;

            case 2:
                velocidad = 3;
                ancho = 90;
                alto = 150;
                vida = 2;
                break;

            case 3:
                velocidad = 4;
                ancho = 70;
                alto = 120;
                vida = 1;
                break;
        }
    }

    public void mover(JugadorAnimado jugador) {
        y += velocidad;
    }

    public void pintar(GraphicsContext graficos) {
        graficos.drawImage(
            App.imagenes.get("enemigo_pickup"),
            x, y,
            ancho, alto
        );
    }

    public Rectangle obtenerRectangulo() {
        return new Rectangle(x + 10, y + 10, ancho - 20, alto - 20);
    }

    public void recibirDanio() {
        vida--;
        if (vida <= 0) {
            activo = false;
        }
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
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
}
