package Fabricas;

import Productos.*;

public class FabricaGourmet implements MenuFactory {

    public Entrada crearEntrada() {
        return new EntradaGourmet();
    }

    public PlatoPrincipal crearPlatoPrincipal() {
        return new PlatoPrincipalGourmet();
    }

    public Bebida crearBebida() {
        return new BebidaGourmet();
    }

    public Postre crearPostre() {
        return new PostreGourmet();
    }
}