package Strategy;

// Interfaz estrategia
interface MetodoPago {
    void pagar(double monto);
}

// Estrategía 1
class PagoTarjeta implements MetodoPago {
    public void pagar(double monto) {
        System.out.println("Pagando $" + monto + " con Tarjeta.");
    }
}

// Estrategía 2
class PagoPayPal implements MetodoPago {
    public void pagar(double monto) {
        System.out.println("Pagando $" + monto + " con PayPal.");
    }
}

// Contexto
class Carrito {
    private MetodoPago metodoPago;

    public void setMetodoPago(MetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }

    public void pagar(double monto) {
        metodoPago.pagar(monto);
    }
}

public class Main {
    public static void main(String[] args) {
        Carrito carrito = new Carrito();

        carrito.setMetodoPago(new PagoTarjeta());
        carrito.pagar(50.0);

        carrito.setMetodoPago(new PagoPayPal());
        carrito.pagar(75.0);
    }
}
