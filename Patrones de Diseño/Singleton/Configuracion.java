package Singleton;

public class Configuracion {
    private static Configuracion instancia;

    private Configuracion() {
        System.out.println("Configuración cargada");
    }

    public static Configuracion getInstance() {
        if (instancia == null) {
            instancia = new Configuracion();
        }
        return instancia;
    }

    public void mostrarMensaje() {
        System.out.println("Usando la misma configuración");
    }
}

 class Main {
    public static void main(String[] args) {
        Configuracion c1 = Configuracion.getInstance();
        Configuracion c2 = Configuracion.getInstance();

        c1.mostrarMensaje();

        System.out.println("¿Es la misma instancia? " + (c1 == c2));
    }
}
