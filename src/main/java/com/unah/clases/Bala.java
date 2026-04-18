package com.unah.clases;

import com.unah.App;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Bala {
    private int x;
    private int y;
    private int velocidad;
    private int ancho;
    private int alto;
    private boolean activa;
    private String indiceImagen;

    public Bala(int x, int y, int velocidad, String indiceImagen) {
        this.x = x;
        this.y = y;
        this.velocidad = velocidad;
        this.indiceImagen = indiceImagen;
        this.ancho = 8;
        this.alto = 20;
        this.activa = true;
    }

    public void mover() {
        this.y -= velocidad;

        if (this.y + this.alto < 0) {
            this.activa = false;
        }
    }

    public void pintar(GraphicsContext graficos) {
        if (!activa) {
            return;
        }

        if (indiceImagen != null && App.imagenes.containsKey(indiceImagen)) {
            graficos.drawImage(App.imagenes.get(indiceImagen), x, y, ancho, alto);
        } else {
            graficos.setFill(Color.RED);
            graficos.fillRect(x, y, ancho, alto);
        }
    }

    public Rectangle obtenerRectangulo() {
        return new Rectangle(this.x, this.y, this.ancho, this.alto);
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
