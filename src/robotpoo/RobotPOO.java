/*
Nombre de Alumno: Alan Escarcega
Fecha: 12/02/2026
Gpo: 08IDPRMA
*/

package robotpoo;

import processing.core.PApplet;

public class RobotPOO extends PApplet {

    Robot robot;
    Robot robot2;
    int modoMovimiento = 0;


    public static void main(String[] args) {
        PApplet.main("robotpoo.RobotPOO");
    }

    @Override
    public void settings() {
        size(800, 600);
    }

    @Override
    public void setup() {
        robot = new Robot(350, 300);
        robot2 = new Robot(150, 300);
    }

@Override
public void draw() {
    background(255);

    if (modoMovimiento == 1) {
        robot.moverHorizontal(this);

    }

    if (modoMovimiento == 2) {
        robot.moverVertical(this);
 
    }

    robot.dibujar(this);
    robot2.dibujar(this);
}

@Override
public void keyPressed() {

    if (key == 'h') {
        modoMovimiento = 1;
    }

    if (key == 'v') {
        modoMovimiento = 2;
    }
}

}
