package com.unah.clases;

import com.unah.App;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Explosion {

    private int x;
    private int y;
    private int frame = 0;
    private boolean activa = true;

    
    private final int columnas = 7;
    private final int totalFrames = 28;

    // Tamaño real del sprite sheet
    private final int anchoFrame = 214;
    private final int altoFrame = 233;

    public Explosion(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void actualizar() {
        frame++;

        if (frame >= totalFrames) {
            activa = false;
        }
    }

    public void pintar(GraphicsContext g) {
        Image img = App.imagenes.get("explosion");

        if (img == null) {
            return;
        }

        int columna = frame % columnas;
        int fila = frame / columnas;

        int sx = columna * anchoFrame;
        int sy = fila * altoFrame;

        g.drawImage(
            img,
            sx, sy,
            anchoFrame, altoFrame,
            x, y,
            80, 80
        );
    }

    public boolean isActiva() {
        return activa;
    }
}