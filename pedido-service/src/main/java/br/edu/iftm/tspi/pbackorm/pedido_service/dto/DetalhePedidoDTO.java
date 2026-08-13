package br.edu.iftm.tspi.pbackorm.pedido_service.dto;

import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
public class DetalhePedidoDTO {
  
    private Integer idPedido;
 
    private Integer idProduto;
    
    private Double precoVenda;

    private Short quantidade;

    private Double desconto;
}