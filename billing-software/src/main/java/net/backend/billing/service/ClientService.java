package net.backend.billing.service;

import java.util.List;

import net.backend.billing.dto.ClientDto;

public interface ClientService {
    ClientDto createClient(ClientDto clientDto);

    ClientDto getClientbyId(Long id);

    List<ClientDto> getAllClient();

    ClientDto updateClientById(Long id, ClientDto updateClient);

    void deleteClient(Long id);
 }