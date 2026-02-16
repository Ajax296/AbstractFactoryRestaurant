package Fabricas;

import Productos.*;

public class FabricaSaludable implements MenuFactory {

    public Entrada crearEntrada() {
        return new EntradaSaludable();
    }

    public PlatoPrincipal crearPlatoPrincipal() {
        return new PlatoPrincipalSaludable();
    }

    public Bebida crearBebida() {
        return new BebidaSaludable();
    }

    public Postre crearPostre() {
        return new PostreSaludable();
    }
}