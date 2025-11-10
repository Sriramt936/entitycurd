package com.example.sri;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class Serviceimple implements Serviceinterface  {

    @Autowired
    repository repository;

    public List<Entity> entitiall() {
        return repository.findAll();
    }

    @Override
    public Entity entityById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Entity createentity(Entity entit) {
        return repository.save(entit);
    }

    @Override
    public Entity updateentity(Long id, Entity entit) {
        return repository.findById(id).map(exsting->
        {
            exsting.setFName(entit .getFName());
            exsting.setLName(entit.getLName());
            exsting.setAdderess(entit.getAdderess());
            exsting.setDofB(entit.getDofB());

            return repository.save(exsting);
        }).orElse(null);
    }

    @Override
    public void deleteentity(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Page<Entity> getentitypage(Pageable pageable) {
        return repository.findAll(pageable);
    }


}
