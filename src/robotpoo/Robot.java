package robotpoo;

import processing.core.PApplet;

public class Robot {

    private float x;
    private float y;
    private float velocidadX;
    private float velocidadY;
    
    // Constructor simple (el que ya usabas)
    public Robot(float x, float y) {
        this.x = x;
        this.y = y;
        this.velocidadX = 3;
        this.velocidadY = 3;
    }

    // Constructor completo (nuevo requerimiento)
    public Robot(float x, float y, float velocidadX, float velocidadY) {
        this.x = x;
        this.y = y;
        this.velocidadX = velocidadX;
        this.velocidadY = velocidadY;
    }

    // Getters
    public float getX() { return x; }
    public float getY() { return y; }
    public float getVelocidadX() { return velocidadX; }
    public float getVelocidadY() { return velocidadY; }

    // Setters
    public void setX(float x) { this.x = x; }
    public void setY(float y) { this.y = y; }
    public void setVelocidadX(float velocidadX) { this.velocidadX = velocidadX; }
    public void setVelocidadY(float velocidadY) { this.velocidadY = velocidadY; }

    public void dibujar(PApplet p) {

        // Cuerpo
        p.fill(150);
        p.rect(x, y, 100, 120);

        // Cabeza
        p.fill(100);
        p.rect(x + 20, y - 60, 60, 60);

        // Antena
        p.stroke(80);
        p.strokeWeight(3);
        p.line(x + 50, y - 60, x + 50, y - 90);

        // Bolita
        p.noStroke();
        p.fill(255, 255, 0);
        p.ellipse(x + 50, y - 95, 15, 15);

        // Ojos
        p.fill(255, 255, 0);
        p.ellipse(x + 35, y - 40, 15, 15);
        p.ellipse(x + 65, y - 40, 15, 15);

        // Brazos y piernas (azul)
        p.fill(0, 0, 255);
        p.rect(x - 20, y + 20, 20, 80);
        p.rect(x + 100, y + 20, 20, 80);
        p.rect(x + 15, y + 120, 20, 40);
        p.rect(x + 65, y + 120, 20, 40);
    }

    public void moverHorizontal(PApplet p) {
        x += velocidadX;

        if (x <= 0 || x + 100 >= p.width) {
            velocidadX *= -1;
        }
    }

    public void moverVertical(PApplet p) {
        y += velocidadY;

        if (y - 60 <= 0 || y + 160 >= p.height) {
            velocidadY *= -1;
        }
    }
}
