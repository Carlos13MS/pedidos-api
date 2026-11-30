package com.tecnoshop.pedidos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class PedidoControllerTest {

	private final PedidoController controller = new PedidoController();
	
	@Test
    void listarDevuelveTresPedidos() {
        assertEquals(3, controller.listar().size());
    }
	
	@Test
    void obtenerPedidoExistenteDevuelve200() {
        ResponseEntity<Pedido> respuesta = controller.obtener(1L);

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals("Lucia Romero", respuesta.getBody().cliente());
    }
	
	@Test
    void obtenerPedidoInexistenteDevuelve404() {
        ResponseEntity<Pedido> respuesta = controller.obtener(99L);

        assertEquals(HttpStatus.NOT_FOUND, respuesta.getStatusCode());
    }
}
