package com.unah.clases;

import com.unah.App;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Item {

    private int x;
    private int y;
    private int tipo; // 1 = moneda, 2 = vida extra
    private int ancho;
    private int alto;
    private int velocidad;
    private boolean activo;

    public Item(int x, int y, int tipo) {
        this.x = x;
        this.y = y;
        this.tipo = tipo;
        this.velocidad = 3;
        this.activo = true;

        switch (tipo) {
            case 1: // moneda
                this.ancho = 28;
                this.alto = 28;
                break;
            case 2: // vida extra
                this.ancho = 60;
                this.alto = 60;
                break;
            default:
                this.ancho = 30;
                this.alto = 30;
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
        if (!activo) {
            return;
        }

        if (tipo == 1) {
            Image img = App.imagenes.get("moneda");
            if (img != null) {
                graficos.drawImage(img, x, y, ancho, alto);
            } else {
                graficos.setFill(Color.GOLD);
                graficos.fillOval(x, y, ancho, alto);
            }
        } else if (tipo == 2) {
            Image img = App.imagenes.get("vida_extra");
            if (img != null) {
                graficos.drawImage(img, x, y, ancho, alto);
            } else {
                graficos.setFill(Color.LIMEGREEN);
                graficos.fillOval(x, y, ancho, alto);
                graficos.setFill(Color.WHITE);
                graficos.fillRect(x + 12, y + 5, 10, 24);
                graficos.fillRect(x + 5, y + 12, 24, 10);
            }
        }
    }

    public Rectangle obtenerRectangulo() {
        return new Rectangle(x + 4, y + 4, ancho - 8, alto - 8);
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public int getTipo() {
        return tipo;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}