package uniandes.dpoo.hamburguesas.tests;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Combo;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;


public class ComboTest {
	
	@Test
	public void getNombreTest() {
		ArrayList<ProductoMenu> items = new ArrayList<>();
		Combo combo = new Combo("todoterreno", 0.93, items);
		assertEquals("todoterreno", combo.getNombre(), "El metodo getNombre no funciona correctamente.");
	}
	
	@Test
	public void getPrecioTest() {
		ArrayList<ProductoMenu> items = new ArrayList<>();
		ProductoMenu producto1 = new ProductoMenu("corral queso", 16000);
		ProductoMenu producto2 = new ProductoMenu("corral", 14000);
		items.add(producto1);
		items.add(producto2);
		
		int esperado = (int)(30000*(1-0.1));
		
		Combo combo = new Combo("corral queso y corral", 0.9, items);
		assertEquals(esperado, combo.getPrecio(), "El metodo getPrecio no fuciona correctamente");
	}
	
	@Test
    public void testGenerarTextoFactura() {
        ProductoMenu gaseosa = new ProductoMenu("Gaseosa", 4000);
        ProductoMenu papas = new ProductoMenu("Papas", 5000);
        ArrayList<ProductoMenu> items = new ArrayList<ProductoMenu>();
        items.add(gaseosa);
        items.add(papas);

        Combo combo = new Combo("Combo Junior", 0.8, items);

        String factura = combo.generarTextoFactura();

        assertTrue("El texto no contiene el nombre del combo", factura.contains("Combo Combo Junior"));
        assertTrue("El texto no muestra correctamente el descuento", factura.contains("Descuento: 0.8"));
	}
	
}
