package br.edu.iftm.tspi.pbackorm.pedido_service.dto.mapper;

import br.edu.iftm.tspi.pbackorm.pedido_service.domain.DetalhePedidoID;
import br.edu.iftm.tspi.pbackorm.pedido_service.domain.DetalhesPedido;
import br.edu.iftm.tspi.pbackorm.pedido_service.domain.Pedido;
import br.edu.iftm.tspi.pbackorm.pedido_service.dto.DetalhePedidoDTO;
import br.edu.iftm.tspi.pbackorm.pedido_service.dto.PedidoDTO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-08-12T21:24:49-0300",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.46.100.v20260624-0231, environment: Java 21.0.11 (Eclipse Adoptium)"
)
@Component
public class PedidoMapperImpl implements PedidoMapper {

    @Override
    public Pedido toEntity(PedidoDTO pedidoDto) {
        if ( pedidoDto == null ) {
            return null;
        }

        Pedido pedido = new Pedido();

        pedido.setId( pedidoDto.getId() );
        pedido.setDataPedido( pedidoDto.getDataPedido() );
        pedido.setIdCliente( pedidoDto.getIdCliente() );
        pedido.setDetalhesPedido( toDetalhesEntityList( pedidoDto.getDetalhesPedido() ) );

        return pedido;
    }

    @Override
    public PedidoDTO toDto(Pedido pedido) {
        if ( pedido == null ) {
            return null;
        }

        PedidoDTO pedidoDTO = new PedidoDTO();

        pedidoDTO.setId( pedido.getId() );
        pedidoDTO.setDataPedido( pedido.getDataPedido() );
        pedidoDTO.setIdCliente( pedido.getIdCliente() );
        pedidoDTO.setDetalhesPedido( toDetalhesDtoList( pedido.getDetalhesPedido() ) );

        return pedidoDTO;
    }

    @Override
    public DetalhePedidoDTO toDetalheDto(DetalhesPedido detalhe) {
        if ( detalhe == null ) {
            return null;
        }

        DetalhePedidoDTO detalhePedidoDTO = new DetalhePedidoDTO();

        detalhePedidoDTO.setIdPedido( detalhePedidoId( detalhe ) );
        detalhePedidoDTO.setIdProduto( detalheIdProdutoId( detalhe ) );
        detalhePedidoDTO.setPrecoVenda( detalhe.getPrecoVenda() );
        detalhePedidoDTO.setQuantidade( detalhe.getQuantidade() );
        detalhePedidoDTO.setDesconto( detalhe.getDesconto() );

        return detalhePedidoDTO;
    }

    @Override
    public DetalhesPedido toDetalheEntity(DetalhePedidoDTO detalheDto) {
        if ( detalheDto == null ) {
            return null;
        }

        DetalhesPedido detalhesPedido = new DetalhesPedido();

        detalhesPedido.setPedido( detalhePedidoDTOToPedido( detalheDto ) );
        detalhesPedido.setId( detalhePedidoDTOToDetalhePedidoID( detalheDto ) );
        detalhesPedido.setPrecoVenda( detalheDto.getPrecoVenda() );
        detalhesPedido.setQuantidade( detalheDto.getQuantidade() );
        detalhesPedido.setDesconto( detalheDto.getDesconto() );

        return detalhesPedido;
    }

    @Override
    public List<DetalhePedidoDTO> toDetalhesDtoList(List<DetalhesPedido> detalhes) {
        if ( detalhes == null ) {
            return null;
        }

        List<DetalhePedidoDTO> list = new ArrayList<DetalhePedidoDTO>( detalhes.size() );
        for ( DetalhesPedido detalhesPedido : detalhes ) {
            list.add( toDetalheDto( detalhesPedido ) );
        }

        return list;
    }

    @Override
    public List<DetalhesPedido> toDetalhesEntityList(List<DetalhePedidoDTO> detalhesDto) {
        if ( detalhesDto == null ) {
            return null;
        }

        List<DetalhesPedido> list = new ArrayList<DetalhesPedido>( detalhesDto.size() );
        for ( DetalhePedidoDTO detalhePedidoDTO : detalhesDto ) {
            list.add( toDetalheEntity( detalhePedidoDTO ) );
        }

        return list;
    }

    @Override
    public List<Pedido> toEntityList(List<PedidoDTO> PedidoDto) {
        if ( PedidoDto == null ) {
            return null;
        }

        List<Pedido> list = new ArrayList<Pedido>( PedidoDto.size() );
        for ( PedidoDTO pedidoDTO : PedidoDto ) {
            list.add( toEntity( pedidoDTO ) );
        }

        return list;
    }

    @Override
    public List<PedidoDTO> toDtoList(List<Pedido> Pedido) {
        if ( Pedido == null ) {
            return null;
        }

        List<PedidoDTO> list = new ArrayList<PedidoDTO>( Pedido.size() );
        for ( Pedido pedido : Pedido ) {
            list.add( toDto( pedido ) );
        }

        return list;
    }

    private Integer detalhePedidoId(DetalhesPedido detalhesPedido) {
        Pedido pedido = detalhesPedido.getPedido();
        if ( pedido == null ) {
            return null;
        }
        return pedido.getId();
    }

    private Integer detalheIdProdutoId(DetalhesPedido detalhesPedido) {
        DetalhePedidoID id = detalhesPedido.getId();
        if ( id == null ) {
            return null;
        }
        return id.getProdutoId();
    }

    protected Pedido detalhePedidoDTOToPedido(DetalhePedidoDTO detalhePedidoDTO) {
        if ( detalhePedidoDTO == null ) {
            return null;
        }

        Pedido pedido = new Pedido();

        pedido.setId( detalhePedidoDTO.getIdPedido() );

        return pedido;
    }

    protected DetalhePedidoID detalhePedidoDTOToDetalhePedidoID(DetalhePedidoDTO detalhePedidoDTO) {
        if ( detalhePedidoDTO == null ) {
            return null;
        }

        DetalhePedidoID detalhePedidoID = new DetalhePedidoID();

        detalhePedidoID.setProdutoId( detalhePedidoDTO.getIdProduto() );

        return detalhePedidoID;
    }
}
