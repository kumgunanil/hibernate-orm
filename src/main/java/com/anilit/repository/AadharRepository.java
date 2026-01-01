package com.anilit.repository;

import com.anilit.entity.AadharEntity;
import com.anilit.entity.CitizenEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AadharRepository implements PanacheRepository<AadharEntity> {

}
