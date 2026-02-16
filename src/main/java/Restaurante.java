import Fabricas.MenuFactory;
import Productos.*;
public class Restaurante {

    private Entrada entrada;
    private PlatoPrincipal plato;
    private Bebida bebida;
    private Postre postre;

    public Restaurante(MenuFactory factory) {
        entrada = factory.crearEntrada();
        plato = factory.crearPlatoPrincipal();
        bebida = factory.crearBebida();
        postre = factory.crearPostre();
    }

    public boolean tieneEntrada() { return entrada != null; }
    public boolean tienePlato() { return plato != null; }
    public boolean tieneBebida() { return bebida != null; }
    public boolean tienePostre() { return postre != null; }

    public void consumirEntrada() {
        if (entrada != null) {
            entrada.servir();
            entrada = null;
            System.out.println("Entrada consumida");
        }
    }

    public void consumirPlatoPrincipal() {
        if (plato != null) {
            plato.servir();
            plato = null;
            System.out.println("Plato principal consumido");
        }
    }

    public void consumirBebida() {
        if (bebida != null) {
            bebida.servir();
            bebida = null;
            System.out.println("Bebida consumida");
        }
    }

    public void consumirPostre() {
        if (postre != null) {
            postre.servir();
            postre = null;
            System.out.println("Postre consumido");
        }
    }

    public boolean menuConsumido() {
        return entrada == null && plato == null && bebida == null && postre == null;
    }
}
