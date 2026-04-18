package com.unah.clases;

import com.unah.App;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.shape.Rectangle;

public class Obstaculo {

    private int x;
    private int y;
    private int velocidad;
    private boolean activo = true;
    private int ancho = 40;
    private int alto = 40;
    private int tipo; // 1 barril, 2 cono, 3 carro destruido

    public Obstaculo(int x, int y, int tipo) {
        this.x = x;
        this.y = y;
        this.tipo = tipo;

        switch (tipo) {
            case 1: // barril
                velocidad = 4;
                ancho = 75;
                alto = 85;
                break;

            case 2: // cono
                velocidad = 5;
                ancho = 75;
                alto = 90;
                break;

            case 3: // carro destruido
                velocidad = 3;
                ancho = 95;
                alto = 130;
                break;

            default:
                velocidad = 4;
                ancho = 40;
                alto = 40;
                break;
        }
    }

    public void mover() {
        y += velocidad;

        if (y > 500) {
            activo = false;
        }
    }

    public void pintar(GraphicsContext graficos) {
        switch (tipo) {
            case 1:
                if (App.imagenes.get("barril") != null) {
                    graficos.drawImage(App.imagenes.get("barril"), x, y, ancho, alto);
                }
                break;

            case 2:
                if (App.imagenes.get("cono") != null) {
                    graficos.drawImage(App.imagenes.get("cono"), x, y, ancho, alto);
                }
                break;

            case 3:
                if (App.imagenes.get("carro_destruido") != null) {
                    graficos.drawImage(App.imagenes.get("carro_destruido"), x, y, ancho, alto);
                }
                break;
        }
    }

    public Rectangle obtenerRectangulo() {
        switch (tipo) {
            case 1: // barril
                return new Rectangle(x + 5, y + 5, ancho - 10, alto - 10);

            case 2: // cono
                return new Rectangle(x + 6, y + 8, ancho - 12, alto - 10);

            case 3: // carro destruido
                return new Rectangle(x + 10, y + 12, ancho - 20, alto - 24);

            default:
                return new Rectangle(x, y, ancho, alto);
        }
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}