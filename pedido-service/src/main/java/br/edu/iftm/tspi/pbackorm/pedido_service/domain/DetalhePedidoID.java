package br.edu.iftm.tspi.pbackorm.pedido_service.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor 
public class DetalhePedidoID{

     @Column(name = "PedidoID")
     private Integer pedidoId;

     @Column(name = "produtoid")
     private Integer produtoId;
}