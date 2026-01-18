package net.backend.billing.mapper;

import net.backend.billing.dto.ClientDto;
import net.backend.billing.entity.Client;

public class ClientMapper {

    // public static Client mapToClientEntity(ClientDto clientDto) {
    //     return new Client(
    //             clientDto.getClientId(),
    //             clientDto.getCompanyId(), 
    //             clientDto.getName(),
    //             clientDto.getAddress(), 
    //             clientDto.getGstNumber(), 
    //             clientDto.getEmail(), 
    //             clientDto.getPhone(), 
    //             null 
    //         );
    // }

    // public static ClientDto mapToClientDto(Client client) {
    //     return new ClientDto(
    //             client.getClientId(),
    //             client.getCompanyId(),
    //             client.getName(),
    //             client.getAddress(),
    //             client.getGstNumber(),
    //             client.getEmail(),
    //             client.getPhone());
    // }

    public static Client mapToClientEntity(ClientDto clientDto) {
    return new 
}

    public static ClientDto mapToClientDto(Client client) {
        return new ClientDto(
                client.getClientId(),
                client.getCompanyId(),
                client.getName(),
                client.getAddress(),
                client.getGstNumber(),
                client.getEmail(),
                client.getPhone()
        );
    }
}


/*
{
    public static Client mapToClientEntity(ClientDto dto, Company company){
        return new Client(
            dto.getClientId(), 
            dto.getName(), 
            dto.getAddress(), 
            dto.getGstNumber(),
            dto.getEmail(), 
            dto.getPhone(), 
            company
        );
    }

    public static ClientDto mapToClientDto(Client entity){
        return new ClientDto(
            entity.getClientId(), 
            entity.getCompany().getCompanyId(),
            entity.getName(), 
            entity.getAddress(),
            entity.getGstNumber(), 
            entity.getEmail(),
            entity.getPhone()
        );
    }
}
*/