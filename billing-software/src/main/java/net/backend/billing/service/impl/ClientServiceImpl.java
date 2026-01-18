package net.backend.billing.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import net.backend.billing.dto.ClientDto;
import net.backend.billing.entity.Client;
import net.backend.billing.exception.ResourceNotFoundException;
import net.backend.billing.mapper.ClientMapper;
import net.backend.billing.repository.ClientRepository;
import net.backend.billing.service.ClientService;

@Service
@AllArgsConstructor
public class ClientServiceImpl implements ClientService {

    private ClientRepository clientRepository;

    @Override
    public ClientDto createClient(ClientDto clientDto) {

        Client client = ClientMapper.mapToClientEntity(clientDto);
        Client savedClient = clientRepository.save(client);

        return ClientMapper.mapToClientDto(savedClient);
    }

    @Override
    public ClientDto getClientbyId(Long clientId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client with Id not found or not Exists"));

        return ClientMapper.mapToClientDto(client);
    }

    @Override
    public List<ClientDto> getAllClient(){
        List<Client> clients = clientRepository.findAll();

        return clients.stream().map(client -> ClientMapper.mapToClientDto(client)).toList(); //collect(Collectors.toList());
    }

    @Override
    public ClientDto updateClientById(Long clientId, ClientDto updateClient) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client with Id not found or not Exists"));

        client.setCompanyId(updateClient.getCompanyId());
        client.setName(updateClient.getName());
        client.setAddress(updateClient.getAddress());
        client.setEmail(updateClient.getEmail());
        client.setGstNumber(updateClient.getGstNumber());
        client.setPhone(updateClient.getPhone());

        Client updatedClientObj = clientRepository.save(client);

        return ClientMapper.mapToClientDto(updatedClientObj);
    }

    @Override
    public void deleteClient(Long clientID) {
        Client client = clientRepository.findById(clientID)
        .orElseThrow(()-> new ResourceNotFoundException("Record already deleted or under process..."));

        System.out.println("The client repo "+client);
        clientRepository.deleteById(clientID);
    }
}
