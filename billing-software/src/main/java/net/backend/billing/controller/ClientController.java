package net.backend.billing.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.AllArgsConstructor;
import net.backend.billing.dto.ClientDto;
import net.backend.billing.service.ClientService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping; 

@AllArgsConstructor
@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private ClientService clientService;

    @PostMapping
    public ResponseEntity<ClientDto> createClient(@RequestBody ClientDto clientDto){
        ClientDto savedClient = clientService.createClient(clientDto);
        return new ResponseEntity<>(savedClient, HttpStatus.CREATED);
    } 

    @GetMapping("{id}")
    public ResponseEntity<ClientDto> getClientbyId(@PathVariable("id") Long clientId){
        ClientDto clientDto = clientService.getClientbyId(clientId);
        return ResponseEntity.ok(clientDto);
    }

    @GetMapping    
    public ResponseEntity<List<ClientDto>> getAllClient(){
        List<ClientDto> clients = clientService.getAllClient();
        return ResponseEntity.ok(clients);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClientDto> updateClientbyId(@PathVariable("id") Long clientId,
                                                    @RequestBody ClientDto clientDto){
        ClientDto updatedclientDto = clientService.updateClientById(clientId, clientDto);
        
        return ResponseEntity.ok(updatedclientDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteClient(@PathVariable("id") Long clientId){
        clientService.deleteClient(clientId);

        return ResponseEntity.ok("Employee Deleted Successfully!");
    }
}
