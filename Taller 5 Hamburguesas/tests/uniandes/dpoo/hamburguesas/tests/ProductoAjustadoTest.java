package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;	
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
import uniandes.dpoo.hamburguesas.mundo.Ingrediente;

public class ProductoAjustadoTest {

    @Test
    public void testGetNombre() {
    	ProductoMenu productoBase = new ProductoMenu("Hamburguesa Sencilla", 15000);
        ProductoAjustado productoAjustado = new ProductoAjustado(productoBase);
        assertEquals("Hamburguesa Sencilla", productoAjustado.getNombre(), "El método getNombre no funciona correctamente.");
    }

    @Test
    public void getPrecioTest() {
    	ProductoMenu productoBase = new ProductoMenu("Hamburguesa Sencilla", 15000);
        ProductoAjustado productoAjustado = new ProductoAjustado(productoBase);
        Ingrediente queso = new Ingrediente("Queso", 2000);
        productoAjustado.agregarIngrediente(queso);
        assertEquals(17000, productoAjustado.getPrecio(), "El metodo getPrecio no funciona correctamente.");
    }

    @Test
    public void testGenerarTextoFactura() {
    	ProductoMenu productoBase = new ProductoMenu("Hamburguesa Sencilla", 15000);
        ProductoAjustado productoAjustado = new ProductoAjustado(productoBase);
        String texto = productoAjustado.generarTextoFactura();

        assertTrue(texto.contains("Hamburguesa Sencilla"), "La factura no contiene el nombre del producto base.");
        assertTrue(texto.contains("0"), "La factura no esta mostrando el precio.");
    }
    
}
