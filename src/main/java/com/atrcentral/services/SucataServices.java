package com.atrcentral.services;

import com.atrcentral.model.Sucata;
import com.atrcentral.repository.SucataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SucataServices {

    @Autowired
    SucataRepository repository;

    public List<Sucata> findAll(){
        return repository.findAll();
    }

    public Sucata findById(Long id){
        return repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Sucata não encontrada com o ID: " + id));
    }

    public Sucata create(Sucata sucata){
        return repository.save(sucata);
    }

    public Sucata update(Sucata sucata){
        Sucata entity = repository.findById(sucata.getId())
                .orElseThrow(() -> new RuntimeException("Não é possível atualizar. Sucata não encontrada com o ID: " + sucata.getId()));

        entity.setcodigoComp(sucata.getcodigoComp());
        entity.setQuantidade(sucata.getQuantidade());
        entity.setOrigem(sucata.getOrigem());

        return repository.save(sucata);
    }

    public void delete(Long id){
        Sucata entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Não é possível deletar. Sucata não encontrada com o ID: " + id));

        repository.delete(entity);
    }

    public List<Sucata> findByPeriodo(LocalDateTime dataInicio, LocalDateTime dataFim) {
        // Garante que a busca comece no primeiro segundo do dia inicial
        LocalDateTime inicioDoDia = dataInicio.withHour(0).withMinute(0).withSecond(0);

        // Garante que a busca vá até o último segundo do dia final
        LocalDateTime fimDoDia = dataFim.withHour(23).withMinute(59).withSecond(59);

        return repository.findByDataSucBetween(inicioDoDia, fimDoDia);
    }

}
