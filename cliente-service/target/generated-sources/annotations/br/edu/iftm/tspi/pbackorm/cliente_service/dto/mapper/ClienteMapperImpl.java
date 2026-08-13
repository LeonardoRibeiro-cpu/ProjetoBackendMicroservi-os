package br.edu.iftm.tspi.pbackorm.cliente_service.dto.mapper;

import br.edu.iftm.tspi.pbackorm.cliente_service.domain.Cliente;
import br.edu.iftm.tspi.pbackorm.cliente_service.dto.ClienteDTO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-08-12T21:54:15-0300",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.46.100.v20260624-0231, environment: Java 21.0.11 (Eclipse Adoptium)"
)
@Component
public class ClienteMapperImpl implements ClienteMapper {

    @Override
    public ClienteDTO toDto(Cliente cliente) {
        if ( cliente == null ) {
            return null;
        }

        ClienteDTO clienteDTO = new ClienteDTO();

        clienteDTO.setIdCliente( cliente.getId() );
        clienteDTO.setNome( cliente.getNome() );
        clienteDTO.setEndereco( cliente.getEndereco() );
        clienteDTO.setCidade( cliente.getCidade() );
        clienteDTO.setCep( cliente.getCep() );
        clienteDTO.setPais( cliente.getPais() );
        clienteDTO.setTelefone( cliente.getTelefone() );
        clienteDTO.setFax( cliente.getFax() );

        return clienteDTO;
    }

    @Override
    public Cliente toEntity(ClienteDTO clienteDTO) {
        if ( clienteDTO == null ) {
            return null;
        }

        Cliente cliente = new Cliente();

        cliente.setId( clienteDTO.getIdCliente() );
        cliente.setNome( clienteDTO.getNome() );
        cliente.setEndereco( clienteDTO.getEndereco() );
        cliente.setCidade( clienteDTO.getCidade() );
        cliente.setCep( clienteDTO.getCep() );
        cliente.setPais( clienteDTO.getPais() );
        cliente.setTelefone( clienteDTO.getTelefone() );
        cliente.setFax( clienteDTO.getFax() );

        return cliente;
    }

    @Override
    public List<Cliente> toEntityList(List<ClienteDTO> clienteDTOList) {
        if ( clienteDTOList == null ) {
            return null;
        }

        List<Cliente> list = new ArrayList<Cliente>( clienteDTOList.size() );
        for ( ClienteDTO clienteDTO : clienteDTOList ) {
            list.add( toEntity( clienteDTO ) );
        }

        return list;
    }

    @Override
    public List<ClienteDTO> toDtoList(List<Cliente> clienteList) {
        if ( clienteList == null ) {
            return null;
        }

        List<ClienteDTO> list = new ArrayList<ClienteDTO>( clienteList.size() );
        for ( Cliente cliente : clienteList ) {
            list.add( toDto( cliente ) );
        }

        return list;
    }
}
