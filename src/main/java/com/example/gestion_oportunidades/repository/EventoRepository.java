package com.example.gestion_oportunidades.repository;

import com.example.gestion_oportunidades.model.Evento;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventoRepository
        extends MongoRepository<Evento, String> {

}