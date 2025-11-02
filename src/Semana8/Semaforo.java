package Semana8;

public class Semaforo extends Thread {
  
    public void run() {
        String[] colores = {"VERDE", "AMARILLO", "ROJO"};
        int i = 0;
        try {
            while (true) {
                System.out.println("Semáforo: " + colores[i]);
                Thread.sleep(2000); 
                i = (i + 1) % colores.length;
            }
        } catch (InterruptedException e) {
            System.out.println("Semáforo detenido.");
        }
    }
}
