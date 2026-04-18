package com.unah.clases;

import com.unah.App;
import javafx.scene.canvas.GraphicsContext;

public class Tile {

    private int x;
    private int y;
    private String indiceImagen;

    public Tile(int x, int y, String indiceImagen) {
        this.x = x;
        this.y = y;
        this.indiceImagen = indiceImagen;
    }

    public void pintar(GraphicsContext graficos) {
        graficos.drawImage(
            App.imagenes.get(indiceImagen),
            x, y,
            1000, 700
        );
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
}