package com.example.sri;

import org.springframework.data.domain.Page;

import org.springframework.data.domain.Pageable;
import java.util.List;

public interface Serviceinterface {


        List<Entity>entitiall();
        Entity entityById(Long id);
        Entity createentity(Entity entit);
        Entity updateentity(Long id, Entity entit);
        void deleteentity(Long id);
        Page<Entity> getentitypage(Pageable pageable);
}
