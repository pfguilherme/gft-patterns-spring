package io.github.pfguilherme.lab_padroes_projeto_spring.service.impl;

import io.github.pfguilherme.lab_padroes_projeto_spring.model.Address;
import io.github.pfguilherme.lab_padroes_projeto_spring.model.AddressRepository;
import io.github.pfguilherme.lab_padroes_projeto_spring.model.Client;
import io.github.pfguilherme.lab_padroes_projeto_spring.model.ClientRepository;
import io.github.pfguilherme.lab_padroes_projeto_spring.service.ClientService;
import io.github.pfguilherme.lab_padroes_projeto_spring.service.ViaCepService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ClientServiceImpl implements ClientService
{
    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private AddressRepository addressRepository;
    @Autowired
    private ViaCepService viaCepService;

    @Override
    public Iterable<Client> findAll()
    {
        return clientRepository.findAll();
    }

    @Override
    public Client findById(Long id)
    {
        Optional<Client> client = clientRepository.findById(id);
        return client.get();
    }

    @Override
    public void insert(Client client)
    {
        String cep = client.getAddress().getCep();
        Address address = addressRepository.findById(cep).orElseGet(() -> addressRepository.save(viaCepService.consultCep(cep)));
        client.setAddress(address);
        clientRepository.save(client);
    }

    @Override
    public void update(Long id, Client client)
    {
        if (clientRepository.existsById(id))
        {
            insert(client);
        }
    }

    @Override
    public void delete(Long id)
    {
        clientRepository.deleteById(id);
    }
}
