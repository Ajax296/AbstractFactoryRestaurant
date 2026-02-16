package Fabricas;

import Productos.Bebida;
import Productos.Entrada;
import Productos.PlatoPrincipal;
import Productos.Postre;

public interface MenuFactory {
    Entrada crearEntrada();
    PlatoPrincipal crearPlatoPrincipal();
    Bebida crearBebida();
    Postre crearPostre();
}
