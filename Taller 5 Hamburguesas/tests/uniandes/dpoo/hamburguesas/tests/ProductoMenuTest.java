package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoMenuTest {

    @Test
    public void testGetNombre() {
        ProductoMenu producto1 = new ProductoMenu("Hamburguesa Sencilla", 15000);
        assertEquals("Hamburguesa Sencilla", producto1.getNombre(), "El método getNombre no funciona correctamente.");
    }

    @Test
    public void testGetPrecio() {
        ProductoMenu producto1 = new ProductoMenu("Hamburguesa Sencilla", 15000);
        assertEquals(15000, producto1.getPrecio(), "El método getPrecio no funciona correctamente.");
    }

    @Test
    public void testGenerarTextoFactura() {
        ProductoMenu producto1 = new ProductoMenu("Hamburguesa Sencilla", 15000);
        ProductoMenu producto2 = new ProductoMenu("Papas Medianas", 6000);
        String factura1 = producto1.generarTextoFactura();
        String factura2 = producto2.generarTextoFactura();
        assertTrue(factura1.contains("Hamburguesa Sencilla"), "El texto de la factura no contiene el nombre del producto.");
        assertTrue(factura1.contains("15000"), "El texto de la factura no contiene el precio del producto.");
        assertTrue(factura2.contains("Papas Medianas"), "El texto de la factura no contiene el nombre del segundo producto.");
        assertTrue(factura2.contains("6000"), "El texto de la factura no contiene el precio del segundo producto.");
    }
}