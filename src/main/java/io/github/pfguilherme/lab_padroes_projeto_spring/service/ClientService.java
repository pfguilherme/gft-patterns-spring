package io.github.pfguilherme.lab_padroes_projeto_spring.service;

import io.github.pfguilherme.lab_padroes_projeto_spring.model.Client;

public interface ClientService
{
    Iterable<Client> findAll();
    Client findById(Long id);
    void insert(Client client);
    void update(Long id, Client client);
    void delete(Long id);
}
