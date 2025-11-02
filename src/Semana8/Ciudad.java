package Semana8;

public class Ciudad {
    public static void main(String[] args) {
        Semaforo semaforo = new Semaforo();
        SensorCoches sensor = new SensorCoches();

        System.out.println("Sistema de tráfico iniciado...");
        semaforo.start();
        sensor.start();

     
    }
}