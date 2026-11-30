package com.tecnoshop.pedidos;

import java.math.BigDecimal;

public record Pedido(Long id, String cliente, BigDecimal total, String estado) {
}
