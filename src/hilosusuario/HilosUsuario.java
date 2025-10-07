
package hilosusuario;

import java.util.Scanner;

public class HilosUsuario {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== PROGRAMA DE SUMA CON HILOS ===");
        System.out.print("¿Cuántos hilos deseas crear? ");
        int numHilos = sc.nextInt();

        // Crear arreglo para guardar los hilos
        SumaRango[] hilos = new SumaRango[numHilos];

        // Pedir al usuario los rangos de cada hilo
        for (int i = 0; i < numHilos; i++) {
            System.out.println("\n--- Configuración del Hilo " + (i + 1) + " ---");
            System.out.print("Inicio del rango: ");
            int inicio = sc.nextInt();
            System.out.print("Fin del rango: ");
            int fin = sc.nextInt();

            if (inicio > fin) {
                System.out.println("❌ El inicio no puede ser mayor que el fin. Se intercambiarán valores.");
                int temp = inicio;
                inicio = fin;
                fin = temp;
            }

            hilos[i] = new SumaRango("Hilo " + (i + 1), inicio, fin);
        }

        // Iniciar todos los hilos
        System.out.println("\n=== INICIANDO HILOS ===");
        for (SumaRango hilo : hilos) {
            hilo.start();
        }

        // Esperar que todos terminen
        for (SumaRango hilo : hilos) {
            try {
                hilo.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Mostrar resultados finales
        System.out.println("\n=== RESULTADOS FINALES ===");
        int sumaTotal = 0;
        for (SumaRango hilo : hilos) {
            System.out.println(hilo.getNombre() + " → suma del " + hilo.getInicio() + " al " + hilo.getFin() + " = " + hilo.getSuma());
            sumaTotal += hilo.getSuma();
        }

        System.out.println("\nSuma total combinada = " + sumaTotal);
        System.out.println("\n✅ Proceso completado con " + numHilos + " hilos.");
    }
}

// Clase que realiza la suma de un rango en un hilo
class SumaRango extends Thread {
    private String nombre;
    private int inicio, fin;
    private int suma;

    public SumaRango(String nombre, int inicio, int fin) {
        this.nombre = nombre;
        this.inicio = inicio;
        this.fin = fin;
    }

    @Override
    public void run() {
        System.out.println(nombre + " comenzando... (Rango: " + inicio + " a " + fin + ")");
        for (int i = inicio; i <= fin; i++) {
            suma += i;
            System.out.println(nombre + " sumando: " + i + " → suma parcial = " + suma);
            try {
                Thread.sleep(100); // retrasa un poco para ver el proceso
            } catch (InterruptedException e) {}
        }
        System.out.println(nombre + " finalizado. Suma total = " + suma);
    }

    public int getSuma() { return suma; }
    public String getNombre() { return nombre; }
    public int getInicio() { return inicio; }
    public int getFin() { return fin; }
}

