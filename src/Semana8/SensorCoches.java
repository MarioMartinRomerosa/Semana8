package Semana8;

import java.util.Random;

public class SensorCoches extends Thread {
    public void run() {
        Random rand = new Random();
        
        try {
            while (true) {
                Thread.sleep(rand.nextInt(3000) + 1000);
                System.out.println("🚗 Coche detectado por el sensor.");
            }
        } catch (InterruptedException e) {
            System.out.println("Sensor de coches apagado.");
        }
    }
}