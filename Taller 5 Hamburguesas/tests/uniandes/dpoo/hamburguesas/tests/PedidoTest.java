package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.mundo.Producto;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class PedidoTest {

    private Pedido pedido;
    private Producto producto1;
    private Producto producto2;

    @BeforeEach
    public void setUp() {
        producto1 = new ProductoMenu("Chunks", 20000);
        producto2 = new ProductoMenu("Papas Medianas", 10000);
        pedido = new Pedido("Juan", "Calle 20 #7-15");
    }

    @Test
    public void testGetIdPedido() {
        Pedido nuevoPedido = new Pedido("Juan", "Calle 10 #2-15");
        assertEquals(1, nuevoPedido.getIdPedido(), "El método getIdPedido no está incrementando correctamente el contador");
    }

    @Test
    public void testGetNombreCliente() {
        assertEquals("Juan", pedido.getNombreCliente(), "El método getNombreCliente no devuelve el nombre correcto");
    }

    @Test
    public void testAgregarProducto() {
        pedido.agregarProducto(producto1);
        pedido.agregarProducto(producto2);
        
        int precioEsperado = (int)((20000 + 10000) * 1.19); 
        assertEquals(precioEsperado, pedido.getPrecioTotalPedido(), "El método agregarProducto o getPrecioTotalPedido no funcionan correctamente");
    }

    @Test
    public void testGenerarTextoFactura() {
        pedido.agregarProducto(producto1);
        pedido.agregarProducto(producto2);

        String factura = pedido.generarTextoFactura();

        assertTrue(factura.contains("Juan"), "La factura no contiene el nombre del cliente");
        assertTrue(factura.contains("Calle 20 #7-15"), "La factura no contiene la dirección");
    }
}