package com.tecnoshop.pedidos;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private static final List<Pedido> PEDIDOS = List.of(
            new Pedido(1L, "Lucia Romero", new BigDecimal("59.90"), "ENVIADO"),
            new Pedido(2L, "Pablo Ortega", new BigDecimal("124.50"), "PENDIENTE"),
            new Pedido(3L, "Elena Vidal", new BigDecimal("18.75"), "ENTREGADO"));

    @GetMapping
    public List<Pedido> listar() {
        return PEDIDOS;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> obtener(@PathVariable Long id) {
        return PEDIDOS.stream()
                .filter(pedido -> pedido.id().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
