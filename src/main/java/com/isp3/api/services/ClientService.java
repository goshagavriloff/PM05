package com.isp3.api.services;

import com.isp3.api.models.Client;
import com.isp3.api.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ClientService implements IService<Client,Integer> {
    @Autowired
    private ClientRepository clientRepository;

    @Override
    public void create(Client client) {
        clientRepository.save(client);
    }

    @Override
    public List<Client> readAll() {
        return clientRepository.findAll();
    }

    @Override
    public Client read(Integer id) {
        return clientRepository.findById(id).orElse(null);
    }

    @Override
    public boolean update(Client client, Integer id) {
        Optional<Client> entity = clientRepository.findById(id);

        if (entity.isPresent()) {
            Client modify=entity.get();
            modify.setName(client.getName());
            modify.setEmail(client.getEmail());
            modify.setPhone(client.getEmail());

            clientRepository.save(modify);

            return true;
        }
        return false;
    }

    @Override
    public boolean delete(Integer id) {
        Optional<Client> entity = clientRepository.findById(id);

        if (entity.isPresent()) {
            clientRepository.delete(entity.get());
            return true;
        }
        return  false;
    }
}