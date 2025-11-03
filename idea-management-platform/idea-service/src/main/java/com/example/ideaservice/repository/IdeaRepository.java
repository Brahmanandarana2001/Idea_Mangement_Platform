package com.example.ideaservice.repository;

import com.example.ideaservice.entity.Idea;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface IdeaRepository {

    Idea save(Idea idea);

    Page<Idea> findAll(Pageable pageable);

    Optional<Idea> findById(Long id);

    void deleteById(Long id);
}
