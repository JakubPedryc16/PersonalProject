package com.example.personalproject.repositories;

import com.example.personalproject.domain.Publisher;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.Repository;

public interface PublisherRepository extends CrudRepository<Publisher, Long> {
}
