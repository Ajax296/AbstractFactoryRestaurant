package Fabricas;

import Productos.*;

public class FabricaVegetariana implements MenuFactory {

    public Entrada crearEntrada() {
        return new EntradaVegetariana();
    }

    public PlatoPrincipal crearPlatoPrincipal() {
        return new PlatoPrincipalVegetariano();
    }

    public Bebida crearBebida() {
        return new BebidaVegetariana();
    }

    public Postre crearPostre() {
        return new PostreVegetariano();
    }
}