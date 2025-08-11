package org.acme.repository;

import org.acme.entity.Buku;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class BukuRepository implements PanacheRepository<Buku> {

}
